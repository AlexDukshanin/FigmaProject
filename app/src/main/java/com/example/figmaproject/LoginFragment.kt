package com.example.figmaproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailInput = view.findViewById<EditText>(R.id.email_input)
        val passwordInput = view.findViewById<EditText>(R.id.password_input)

        // Обработчик для кнопки Login
        view.findViewById<Button>(R.id.login_button).setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            // Логика входа
        }

        // Обработчик для кнопки Forgot Password
        view.findViewById<TextView>(R.id.forgot_password).setOnClickListener {
            // Логика восстановления пароля
            showMessage("Forgot Password clicked")
        }

        // Обработчик для текста Sign Up
        view.findViewById<TextView>(R.id.text_sign_up).setOnClickListener {
            (parentFragment as? AuthFragment)?.showRegisterFragment()
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}