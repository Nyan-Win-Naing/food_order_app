package org.example.foodorder

import androidx.compose.ui.window.ComposeUIViewController
import org.example.foodorder.core.persistence.getDatabaseBuilderIOS

fun MainViewController() = ComposeUIViewController {
    val databaseBuilder = getDatabaseBuilderIOS()
    App(databaseBuilder)
}