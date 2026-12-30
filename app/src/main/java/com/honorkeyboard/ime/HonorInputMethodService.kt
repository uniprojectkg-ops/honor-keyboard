package com.honorkeyboard.ime

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class HonorInputMethodService : InputMethodService() {

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(16, 16, 16, 16)
        }

        val spaceBtn = Button(this).apply {
            text = "Space"
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val backBtn = Button(this).apply {
            text = "⌫"
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        root.addView(spaceBtn)
        root.addView(backBtn)
        return root
    }
}
