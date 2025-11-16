package com.example.figmaproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.login_link).setOnClickListener {
            (parentFragment as? AuthFragment)?.showLoginFragment()
        }

        // Здесь можно добавить обработчики для кнопки регистрации и полей ввода
        view.findViewById<Button>(R.id.register_button).setOnClickListener {
            // Логика регистрации
        }
    }
}