package com.example.presensiapp

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.presensiapp.databinding.DialogExitBinding

class DialogExit : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val binding = DialogExitBinding.inflate(layoutInflater)

        val builder = AlertDialog.Builder(requireActivity())
        builder.setView(binding.root)

        binding.btnYes.setOnClickListener {
            requireActivity().finish()
        }

        binding.btnNo.setOnClickListener {
            dismiss()
        }

        return builder.create()
    }
}
