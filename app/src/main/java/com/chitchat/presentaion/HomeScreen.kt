package com.chitchat.presentaion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.chitchat.ui.theme.custom_theme.ChitChatAppTheme
import com.chitchat.util.custom_component_compose.CustomCircular3DButton

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    logOut: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Lightweight instant messaging",
            style = ChitChatAppTheme.typography.text18W500,
            color = ChitChatAppTheme.colorScheme.blackGrey
        )
        CustomCircular3DButton(
            onClick = logOut,
            text = "Log Out"
        )
    }
}