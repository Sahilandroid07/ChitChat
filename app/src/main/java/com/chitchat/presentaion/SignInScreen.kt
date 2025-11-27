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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.chitchat.ROUTE_HOME
import com.chitchat.ROUTE_SiGNUP
import com.chitchat.data.Response
import com.chitchat.presentaion.firebase_auth.FirebaseAuthViewModel
import com.chitchat.ui.theme.custom_theme.ChitChatAppTheme
import com.chitchat.util.custom_component_compose.CustomCircular3DButton
import com.chitchat.util.custom_component_compose.CustomEditTextWithLeadAndTrailIcon

@Composable
fun SignInScreen(
    viewModel: FirebaseAuthViewModel?,
    navController: NavHostController
) {
    SignInComponent(
        navController = navController,
        viewModel = viewModel
    )
}

@Composable
fun SignInComponent(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: FirebaseAuthViewModel? = null,
) {
    val annotatedString = buildAnnotatedString {
        withStyle(style = SpanStyle(color = ChitChatAppTheme.colorScheme.blackGrey)) {
            append("Don't have an account? ")
        }
        pushStringAnnotation(tag = "Sign Up", annotation = "Sign up")
        withStyle(style = SpanStyle(color = ChitChatAppTheme.colorScheme.teal)) {
            append("Sign up")
        }
        pop()
    }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val loginFlow = viewModel?.userState?.collectAsStateWithLifecycle()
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
                text = "Login to your account",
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
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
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
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done,
                modifier = Modifier
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = "Enter password"
                )
            }
            CustomCircular3DButton(
                text = "Sign in",
                textColor = ChitChatAppTheme.colorScheme.white,
                buttonColor = ChitChatAppTheme.colorScheme.darkBlue,
                buttonSpaceColor = ChitChatAppTheme.colorScheme.lightBlue,
                onClick = {
                    viewModel?.login(email = email, password = password)
                },
                modifier = Modifier
                    .padding(top = 40.dp)
            )
        }
        Text(
            text = annotatedString,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 30.dp)
                .clickable {
                    navController.navigate(ROUTE_SiGNUP)
                }
        )
        loginFlow?.value?.let {
            when(it) {
                is Response.Error -> {
                    val context = LocalContext.current
                    Toast.makeText(context, "You are not existing user please sign up", Toast.LENGTH_LONG).show()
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
fun SignInPreview() {
    SignInComponent(
        navController = rememberNavController(),
        viewModel = null
    )
}