package com.example.git

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.git.ui.theme.GitTheme
// رنگ آبی یعنی تغییراتی داخل آن ها ایجاد شده است
//رنگ سبز یعنی هنوز به گیت اضافه نشده است
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitTheme {

            }
        }
    }
}

