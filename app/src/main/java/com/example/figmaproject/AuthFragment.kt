package com.example.figmaproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class AuthFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_auth, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showLoginFragment()
    }

    fun showLoginFragment() {
        childFragmentManager.beginTransaction()
            .replace(R.id.auth_content_frame, LoginFragment())
            .commit()
    }

    fun showRegisterFragment() {
        childFragmentManager.beginTransaction()
            .replace(R.id.auth_content_frame, RegisterFragment())
            .commit()
    }
}
