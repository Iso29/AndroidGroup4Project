package com.example.myfirstandroidproject.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.myfirstandroidproject.R
import com.example.myfirstandroidproject.databinding.FragmentABinding

private const val ARG_PARAM1 = "param2"

class FragmentA : Fragment() {

    private var param1: String? = null
    private var binding: FragmentABinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentABinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding?.textView?.setOnClickListener {
            findNavController().navigate(
                FragmentADirections.actionFragmentAToFragmentB("12381631"),
                navOptions = navOptions {
                    popUpTo(R.id.fragmentA) {
                        inclusive = true
                    }
                }
            )
        }

    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String) =
            FragmentA().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                }
            }
    }
}