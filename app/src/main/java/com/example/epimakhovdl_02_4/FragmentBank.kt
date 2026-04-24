package com.example.epimakhovdl_02_4

import android.app.Fragment
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class FragmentBank : androidx.fragment.app.Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_bank, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editLogin = view.findViewById<EditText>(R.id.edit_login)
        val editPassword = view.findViewById<EditText>(R.id.edit_password)
        val btnEnter = view.findViewById<Button>(R.id.btn_enter)

        val prefs = requireActivity().getPreferences(Context.MODE_PRIVATE)

        val savedLogin = prefs.getString("login", "")
        val savedPassword = prefs.getString("pass", "")


        btnEnter.setOnClickListener{
            val login = editLogin.text.toString()
            val pass = editPassword.text.toString()

            if (login.isEmpty() || pass.isEmpty()) {
                Snackbar.make(view, "Введите логин и пароль", Snackbar.LENGTH_SHORT).setAction("OK"){}.show()
            }
            else if (savedLogin.isNullOrEmpty()) {
                prefs.edit()
                    .putString("login", login)
                    .putString("pass", pass)
                    .apply()

                parentFragmentManager.beginTransaction()
                    .replace(R.id.main_fragment, FragmentCredit())
                    .commit()
            }
            else if (login == savedLogin && pass == savedPassword) {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.main_fragment, FragmentCredit())
                    .commit()
            }
            else {
                Snackbar.make(view, "Неверный логин или пароль", Snackbar.LENGTH_SHORT).setAction("OK"){}.show()
            }
        }
    }
}