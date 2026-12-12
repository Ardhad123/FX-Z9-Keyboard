package com.fx.z9keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.content.res.ColorStateList
import android.view.View
import android.view.ViewGroup
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.LinearLayout

class Z9KeyboardService : InputMethodService() {
    private var numberMode = false
    private val cipher = mapOf(
        'A' to "◈", 'B' to "△", 'C' to "⊗", 'D' to "◆", 'E' to "⌖",
        'F' to "⊕", 'G' to "∇", 'H' to "⌗", 'I' to "⟟", 'J' to "⟒",
        'K' to "⌁", 'L' to "⊙", 'M' to "⧫", 'N' to "∆", 'O' to "⌘",
        'P' to "⊛", 'Q' to "⊞", 'R' to "⊠", 'S' to "⊡", 'T' to "⊚",
        'U' to "⊓", 'V' to "⊔", 'W' to "⊕̇", 'X' to "⊖", 'Y' to "⊜",
        'Z' to "⊝"
    )

    override fun onCreateInputView(): View {
        return buildKeyboard()
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        numberMode = false
        setInputView(buildKeyboard())
    }

    private fun buildKeyboard(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 8, 4, 8)
            setBackgroundColor(Color.rgb(20, 20, 25))
        }

        val rows = if (numberMode) {
            listOf(
                listOf("1","2","3","4","5","6","7","8","9","0"),
                listOf("@","#","$","%","&","-","+","(",")","/"),
                listOf("*","\"","'",":",";","!","?"),
                listOf("ABC","SPACE","⌫","ENTER")
            )
        } else {
            listOf(
                listOf("Q","W","E","R","T","Y","U","I","O","P"),
                listOf("A","S","D","F","G","H","J","K","L"),
                listOf("Z","X","C","V","B","N","M"),
                listOf("123",",","SPACE",".","⌫","ENTER")
            )
        }

        rows.forEachIndexed { index, row ->
            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            row.forEach { key ->
                val label = when {
                    key.length == 1 && key[0].isLetter() -> cipher[key[0]] ?: key
                    else -> key
                }
                val button = Button(this).apply {
                    text = label
                    isAllCaps = false
                    textSize = if (key == "SPACE") 13f else 18f
                    setTextColor(Color.WHITE)
                    backgroundTintList = ColorStateList.valueOf(
                        if (key in listOf("SPACE", "ENTER", "⌫", "123", "ABC"))
                            Color.rgb(74, 66, 94) else Color.rgb(48, 48, 58)
                    )
                    minWidth = 0
                    minimumWidth = 0
                    minHeight = 0
                    minimumHeight = 0
                    setPadding(1, 0, 1, 0)
                    setOnClickListener { handleKey(key) }
                }
                val weight = if (key == "SPACE") 3.2f else if (key in listOf("123","ABC","ENTER","⌫")) 1.35f else 1f
                val params = LinearLayout.LayoutParams(0, if (index == rows.lastIndex) dp(48) else dp(48), weight)
                params.setMargins(2, 3, 2, 3)
                line.addView(button, params)
            }
            root.addView(line, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ))
        }
        return root
    }

    private fun handleKey(key: String) {
        val ic = currentInputConnection ?: return
        when (key) {
            "SPACE" -> ic.commitText(" ", 1)
            "⌫" -> ic.deleteSurroundingText(1, 0)
            "ENTER" -> {
                val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                if (action != null && action != EditorInfo.IME_ACTION_NONE &&
                    action != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic.performEditorAction(action)
                } else {
                    ic.commitText("\n", 1)
                }
            }
            "123" -> { numberMode = true; setInputView(buildKeyboard()) }
            "ABC" -> { numberMode = false; setInputView(buildKeyboard()) }
            else -> {
                val output = if (key.length == 1 && key[0].isLetter()) cipher[key[0]] ?: key else key
                ic.commitText(output, 1)
            }
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
