package com.chitchat.presentaion

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.chitchat.ROUTE_HOME
import com.chitchat.data.Response
import com.chitchat.presentaion.firebase_auth.FirebaseAuthViewModel
import com.chitchat.ui.theme.custom_theme.ChitChatAppTheme
import com.chitchat.util.custom_component_compose.CustomCircular3DButton
import com.chitchat.util.custom_component_compose.CustomEditTextWithLeadAndTrailIcon

@Composable
fun SignUpScreen(
    viewModel: FirebaseAuthViewModel?,
    navController: NavHostController
) {
    SignUpComponent(
        viewModel = viewModel,
        navController = navController
    )
}

@Composable
fun SignUpComponent(
    modifier: Modifier = Modifier,
    viewModel: FirebaseAuthViewModel? = null,
    navController: NavHostController
) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val signUpFlow = viewModel?.signUpState?.collectAsStateWithLifecycle()
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = ChitChatAppTheme.colorScheme.offWhite)
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
        ) {
//                Image(
//                    painter = painterResource(id = ),
//                    contentDescription = "Logo"
//                )
            Text(
                text = "Lightweight instant messaging",
                style = ChitChatAppTheme.typography.text18W500,
                color = ChitChatAppTheme.colorScheme.blackGrey
            )
            Text(
                text = "Create your account",
                style = ChitChatAppTheme.typography.text18W500,
                color = ChitChatAppTheme.colorScheme.blackGrey,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp)
            )
            CustomEditTextWithLeadAndTrailIcon(
                value = email,
                onValueChange = {
                    email = it
                },
                backgroundColor = Color.Transparent,
                borderColor = ChitChatAppTheme.colorScheme.grey,
                modifier = Modifier
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = "Enter email"
                )
            }
            CustomEditTextWithLeadAndTrailIcon(
                value = password,
                onValueChange = {
                    password = it
                },
                backgroundColor = Color.Transparent,
                borderColor = ChitChatAppTheme.colorScheme.grey,
                modifier = Modifier
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = "Enter password"
                )
            }
            CustomEditTextWithLeadAndTrailIcon(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                },
                backgroundColor = Color.Transparent,
                borderColor = ChitChatAppTheme.colorScheme.grey,
                modifier = Modifier
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = "Confirm password"
                )
            }
            CustomCircular3DButton(
                onClick = {
                    viewModel?.signup(email = email, password = password, name = confirmPassword)
                    Toast.makeText(context, "Working", Toast.LENGTH_LONG).show()
                },
                text = "Sign Un",
                textColor = ChitChatAppTheme.colorScheme.white,
                buttonColor = ChitChatAppTheme.colorScheme.darkBlue,
                buttonSpaceColor = ChitChatAppTheme.colorScheme.lightBlue,
                modifier = Modifier
                    .padding(top = 40.dp)
            )
        }
        signUpFlow?.value?.let {
            when(it) {
                is Response.Error -> {
                    Toast.makeText(context, it.message, Toast.LENGTH_LONG).show()
                }
                is Response.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is Response.Success -> {
                    LaunchedEffect(Unit) {
                        navController.navigate(ROUTE_HOME) {
                            popUpTo(ROUTE_HOME) { inclusive = true }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun SignUpPreview() {
    SignUpComponent(
        navController = rememberNavController()
    )
}