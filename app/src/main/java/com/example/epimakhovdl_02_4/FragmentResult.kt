package com.example.epimakhovdl_02_4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText

class FragmentResult : androidx.fragment.app.Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnReg = view.findViewById<Button>(R.id.btn_reg)


        btnReg.setOnClickListener {

            parentFragmentManager.beginTransaction()
                .replace(R.id.main_fragment, FragmentBank())
                .commit()
        }
    }
}