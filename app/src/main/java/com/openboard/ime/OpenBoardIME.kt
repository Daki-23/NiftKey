package com.openboard.ime

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import com.openboard.R

class OpenBoardIME : InputMethodService() {
    override fun onCreateInputView(): View {
        return layoutInflater.inflate(R.layout.view_keyboard_blank, null)
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
    }

    override fun onFinishInput() {
        super.onFinishInput()
    }
}
