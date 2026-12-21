package com.example.myfirstandroidproject.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.myfirstandroidproject.R

private const val ARG_PARAM1 = "param1"

class FragmentB : Fragment() {

    private val navArg: FragmentBArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_b, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.titleTV).setOnClickListener {
            Toast.makeText(
                activity,
                "${navArg.phoneNumber}",
                Toast.LENGTH_SHORT
            ).show()
        }

//        requireActivity()
//            .onBackPressedDispatcher
//            .addCallback(
//                viewLifecycleOwner,
//                CustomBackPressImpl(
//                    requireActivity()
//                )
//            )
    }

    companion object {

        @JvmStatic
        fun newInstance(param1: String) =
            FragmentB().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                }
            }
    }
}