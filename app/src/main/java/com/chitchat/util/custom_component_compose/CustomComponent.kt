package com.chitchat.util.custom_component_compose

import android.view.MotionEvent
import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.chitchat.ui.theme.custom_theme.ChitChatAppTheme
import com.chitchat.ui.theme.custom_theme.ChitChatColor

@Composable
fun CustomEditTextWithLeadAndTrailIcon(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    backgroundColor: Color = ChitChatAppTheme.colorScheme.mintGreen,
    shape: CornerBasedShape = ChitChatAppTheme.shapes.roundedCorner24,
    width: Dp = 1.dp,
    borderColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    leadingIcon: Int? = null,
    leadingIconClick: () -> Unit = {},
    trailingIcon: Int? = null,
    trailingIconClick: () -> Unit = {},
    textStyle: TextStyle = ChitChatAppTheme.typography.text16W500,
    focusedLabelColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    unfocusedLabelColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    focusedTextColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    unfocusedTextColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    cursorColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    imeAction: ImeAction = ImeAction.Next,
    keyboardType: KeyboardType = KeyboardType.Text,
    content: @Composable () -> Unit
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            errorContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedLabelColor = focusedLabelColor,
            unfocusedLabelColor = unfocusedLabelColor,
            focusedTextColor = focusedTextColor,
            unfocusedTextColor = unfocusedTextColor,
            cursorColor = cursorColor
        ),
        textStyle = textStyle,
        placeholder = {
            content()
        },
        keyboardOptions = KeyboardOptions(
            imeAction = imeAction,
            keyboardType = keyboardType
        ),
        singleLine = true,
        leadingIcon = {
            if (leadingIcon != null) {
                Image(
                    painter = painterResource(id = leadingIcon),
                    contentDescription = "Search",
                    modifier = Modifier.clickable { leadingIconClick() }
                )
            }
        },
        trailingIcon = {
            if (trailingIcon != null) {
                IconButton(onClick = { trailingIconClick() }) {
                    Image(
                        painter = painterResource(id = trailingIcon),
                        contentDescription = "Menu and grid",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = backgroundColor,
                shape = shape
            )
            .border(
                width = width,
                color = borderColor,
                shape = shape
            ),
    )
}

@Composable
fun CustomEditText(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    backgroundColor: Color = ChitChatAppTheme.colorScheme.mintGreen,
    shape: CornerBasedShape = ChitChatAppTheme.shapes.roundedCorner24,
    textStyle: TextStyle = ChitChatAppTheme.typography.text16W500,
    focusedLabelColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    unfocusedLabelColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    focusedTextColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    unfocusedTextColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    cursorColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    imeAction: ImeAction = ImeAction.Next,
    content: @Composable () -> Unit
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            errorContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedLabelColor = focusedLabelColor,
            unfocusedLabelColor = unfocusedLabelColor,
            focusedTextColor = focusedTextColor,
            unfocusedTextColor = unfocusedTextColor,
            cursorColor = cursorColor
        ),
        textStyle = textStyle,
        placeholder = {
            content()
        },
        keyboardOptions = KeyboardOptions(
            imeAction = imeAction
        ),
        singleLine = true,
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = backgroundColor,
                shape = shape
            ),
    )
}

@Composable
fun RoundedCustomButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    buttonText: String? = "Continue",
    buttonColor: Color = ChitChatAppTheme.colorScheme.teal,
    disableButtonColor: Color = ChitChatAppTheme.colorScheme.offWhite,
    paddingValues: PaddingValues = PaddingValues(vertical = 8.dp),
    textStyle: TextStyle = ChitChatAppTheme.typography.text20W500,
    textColor: Color = ChitChatAppTheme.colorScheme.blackGrey,
    isEnable: Boolean = true
) {
    val containerColor = if (isEnable) buttonColor else disableButtonColor
    Button(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
        ),
        enabled = isEnable,
        onClick = { onClick() }
    ) {
        Text(
            modifier = Modifier
                .padding(paddingValues),
            text = buttonText ?: "",
            style = textStyle,
            color = textColor
        )
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun CustomCircular3DButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    icon: Int? = null,
    text: String,
    textColor: Color = ChitChatAppTheme.colorScheme.black,
    buttonColor: Color = Color(0xFFF4FFD9),
    buttonSpaceColor: Color = Color(0XFF81D829)
) {
    var isPressed by remember { mutableStateOf(false) }

    val offsetY by animateDpAsState(
        targetValue = if (isPressed) 0.dp else (-7).dp,
        label = "offsetY"
    )
    Box(
        modifier = modifier
            .height(56.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = buttonSpaceColor, shape = CircleShape)
        )
        Box(
            modifier = Modifier
                .offset(y = offsetY)
                .fillMaxSize()
                .background(buttonColor, shape = CircleShape)
                .pointerInteropFilter {
                    when (it.action) {
                        MotionEvent.ACTION_DOWN -> {
                            isPressed = true
                        }

                        MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                            isPressed = false
                            if (it.action == MotionEvent.ACTION_UP) onClick()
                        }
                    }
                    true
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = ChitChatAppTheme.typography.text16W500,
                color = textColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StartAlignedTitleAppBar(
    modifier: Modifier = Modifier,
    title: String? = null,
    @DrawableRes startIcon: Int?= null,
    @DrawableRes endIcon: Int? = null,
    startIconTint: Color = ChitChatAppTheme.colorScheme.black,
    startIconPaddingValues: PaddingValues = PaddingValues(start = 20.dp, top = 20.dp, bottom = 20.dp),
    endContent: (@Composable () -> Unit)? = null,
    onStartNav: () -> Unit = {},
    onEndNav: () -> Unit = {},
    textColor: Color = ChitChatAppTheme.colorScheme.black
) {
    val iconBgShape = RoundedCornerShape(8.dp)
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        startIcon?.let { sIcon ->
            Icon(
                painter = painterResource(id = sIcon),
                contentDescription = "Nav Icon",
                tint = startIconTint,
                modifier = Modifier
                    .padding(paddingValues = startIconPaddingValues)
                    .shadow(
                        elevation = 8.dp,
                        shape = iconBgShape
                    )
                    .background(
                        color = ChitChatAppTheme.colorScheme.white,
                        shape = iconBgShape
                    )
                    .clip(shape = iconBgShape)
                    .clickable(onClick = onStartNav)
                    .padding(start = 12.dp, end = 14.dp, top = 10.dp, bottom = 10.dp)
            )
        }

        title?.let { titleNotNull ->
            Text(
                text = titleNotNull,
                style = ChitChatAppTheme.typography.text18W500.copy(
                    color = textColor
                ),
                modifier = Modifier.weight(1f)
            )
        } ?: Spacer(modifier = Modifier.weight(1f))
        Box(modifier = Modifier.padding(end = 6.dp)) {
            if (endContent != null) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .clickable { onEndNav() }
                ) {
                    endContent()
                }
            } else {
                endIcon?.let { endIc ->
                    IconButton(
                        onClick = { onEndNav() },
                        modifier = Modifier
                    ) {
                        Image(
                            painter = painterResource(id = endIc),
                            contentDescription = "End Icon",
                        )
                    }
                }
            }
        }
    }
}