package com.chitchat.presentaion.profile

import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.chitchat.domain.model.User
import com.chitchat.presentaion.bottom_nav.BottomNavItem
import com.chitchat.ui.theme.custom_theme.ChitChatAppTheme
import com.chitchat.util.custom_component_compose.CustomEditTextWithLeadAndTrailIcon
import com.chitchat.util.custom_component_compose.StartAlignedTitleAppBar

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ProfileScreen(
    profileViewModel: ProfileViewModel = hiltViewModel(),
    navController: NavController,
//    snackbarHostState: SnackbarHostState,
    keyboardController: SoftwareKeyboardController? = null
) {

    val toastMessage = profileViewModel.toastMessage.value
    val context = LocalContext.current
    LaunchedEffect(key1 = toastMessage) {
        if (toastMessage != "") {
            Toast.makeText(context, toastMessage, Toast.LENGTH_LONG).show()
        }
    }
    var isLoading by remember {
        mutableStateOf(false)
    }
    isLoading = profileViewModel.isLoading.value
    var userDataFromFirebase by remember { mutableStateOf(User()) }
    userDataFromFirebase = profileViewModel.userDataStateFromFirebase.value

    var email by remember {
        mutableStateOf("")
    }
    email = userDataFromFirebase.userEmail

    var name by remember { mutableStateOf("") }
    name = userDataFromFirebase.userName

    var surName by remember {
        mutableStateOf("")
    }
    surName = userDataFromFirebase.userSurName
    var bio by remember { mutableStateOf("") }
    bio = userDataFromFirebase.userBio

    var phoneNumber by remember { mutableStateOf("") }
    phoneNumber = userDataFromFirebase.userPhoneNumber

    var userDataPictureUrl by remember { mutableStateOf("") }
    userDataPictureUrl = userDataFromFirebase.userProfilePictureUrl

    val scrollState = rememberScrollState()

    var updatedImage by remember {
        mutableStateOf<Uri?>(null)
    }
    val isUserSignOut = profileViewModel.isUserSignOutState.value
    LaunchedEffect(key1 = isUserSignOut) {
        if (isUserSignOut) {
            navController.popBackStack()
            navController.navigate(BottomNavItem.SignIn.fullRoute)
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = ChitChatAppTheme.colorScheme.white)
            .imePadding()
    ) {
        StartAlignedTitleAppBar()
        Surface(
            modifier = Modifier
                .focusable(true)
                .background(color = ChitChatAppTheme.colorScheme.white)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { keyboardController?.hide() })
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = ChitChatAppTheme.colorScheme.white)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(scrollState),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ProfileScreenComponent(
                    isLoading = isLoading,
                    userDataPictureUrl = userDataPictureUrl,
                    email = email,
                    name = name,
                    bio = bio,
                    surName = surName,
                    phoneNumber = phoneNumber,
                    onValueName = { name = it },
                    onValueSurName = { surName = it },
                    onValueBio = { bio = it },
                    onValuePhoneNumber = { phoneNumber = it },
                    profileViewModel = profileViewModel,
                    updatedImage = updatedImage
                )
            }
        }
    }
}

@Composable
fun ProfileScreenComponent(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    userDataPictureUrl: String,
    email: String,
    name: String,
    surName: String,
    bio: String,
    phoneNumber: String,
    onValueName: (String) -> Unit,
    onValueSurName: (String) -> Unit,
    onValueBio: (String) -> Unit,
    onValuePhoneNumber: (String) -> Unit,
    updatedImage: Uri?,
    profileViewModel: ProfileViewModel? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        if (isLoading) {
            CircularProgressIndicator()
        } else {
            Box(
                contentAlignment = Alignment.Center,
            ) {
                ChooseProfilePicFromGallery(userDataPictureUrl) {
                    if (it != null) {
                        profileViewModel?.uploadPictureToFirebase(it)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = email, style = MaterialTheme.typography.titleMedium)
            CustomEditTextWithLeadAndTrailIcon(
                value = name,
                onValueChange = { onValueName },
            ) {
                Text("Full name")
            }
            CustomEditTextWithLeadAndTrailIcon(
                value = surName,
                onValueChange = { onValueSurName },
            ) {
                Text("Surname")
            }
            CustomEditTextWithLeadAndTrailIcon(
                value = bio,
                onValueChange = { onValueBio },
            ) {
                Text("About You")
            }
            CustomEditTextWithLeadAndTrailIcon(
                value = phoneNumber,
                onValueChange = { onValuePhoneNumber },
            ) {
                Text("Phone Number")
            }
            Button(
                modifier = Modifier
                    .padding(top = 24.dp)
                    .fillMaxWidth(),
                onClick = {
                    if (name != "") {
                        profileViewModel?.updateProfileToFirebase(User(userName = name))
                    }
                    if (surName != "") {
                        profileViewModel?.updateProfileToFirebase(User(userSurName = surName))
                    }
                    if (bio != "") {
                        profileViewModel?.updateProfileToFirebase(User(userBio = bio))
                    }
                    if (phoneNumber != "") {
                        profileViewModel?.updateProfileToFirebase(User(userPhoneNumber = phoneNumber))
                    }
                },
                enabled = updatedImage != null || name != "" || surName != "" || bio != "" || phoneNumber != ""
            ) {
                Text(text = "Save Profile", style = MaterialTheme.typography.titleMedium)
            }
//                    LogOutCustomText {
//                        profileViewModel.setUserStatusToFirebaseAndSignOut(UserStatus.OFFLINE)
//                    }
            Spacer(modifier = Modifier.height(50.dp))
        }
    }
}

@Preview
@Composable
fun ProfileScreenPreview() {
    ProfileScreenComponent(
        isLoading = false,
        userDataPictureUrl = "userDataPictureUrl",
        email = "email",
        name = "name",
        bio = "bio",
        surName = "surName",
        phoneNumber = "phoneNumber",
        onValueName = { it },
        onValueSurName = {  it },
        onValueBio = { it },
        onValuePhoneNumber = {  it },
        updatedImage = null,

    )
}