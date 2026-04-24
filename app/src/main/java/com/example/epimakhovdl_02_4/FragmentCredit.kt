package com.example.epimakhovdl_02_4

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class FragmentCredit : androidx.fragment.app.Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_credit, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnRes = view.findViewById<Button>(R.id.btn_res)


        btnRes.setOnClickListener {

            parentFragmentManager.beginTransaction()
                .replace(R.id.main_fragment, FragmentResult())
                .commit()
        }

    }
}