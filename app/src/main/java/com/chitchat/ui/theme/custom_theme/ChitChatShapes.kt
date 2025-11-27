package com.chitchat.ui.theme.customtheme

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

class ChitChatShapes {
    val topRoundedCorner20: CornerBasedShape = ChitChatDefaultShapes.topRoundedCorner20
    val bottomRoundedCorner20: CornerBasedShape = ChitChatDefaultShapes.bottomRoundedCorner20
    val roundedCorner20: CornerBasedShape = ChitChatDefaultShapes.roundedCorner20
    val topRoundedCorner24: CornerBasedShape = ChitChatDefaultShapes.topRoundedCorner24
    val bottomRoundedCorner24: CornerBasedShape = ChitChatDefaultShapes.bottomRoundedCorner24
    val roundedCorner24: CornerBasedShape = ChitChatDefaultShapes.roundedCorner24
    val topRoundedCorner32: CornerBasedShape = ChitChatDefaultShapes.topRoundedCorner32
    val bottomRoundedCorner32: CornerBasedShape = ChitChatDefaultShapes.bottomRoundedCorner32
    val roundedCorner32: CornerBasedShape = ChitChatDefaultShapes.roundedCorner32
}

object ChitChatDefaultShapes {
    val topRoundedCorner20: CornerBasedShape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    val bottomRoundedCorner20: CornerBasedShape = RoundedCornerShape(bottomEnd = 20.dp, bottomStart = 20.dp)
    val roundedCorner20: CornerBasedShape = RoundedCornerShape(20.dp)
    val topRoundedCorner24: CornerBasedShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    val bottomRoundedCorner24: CornerBasedShape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
    val roundedCorner24: CornerBasedShape = RoundedCornerShape(24.dp)
    val topRoundedCorner32: CornerBasedShape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    val bottomRoundedCorner32: CornerBasedShape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
    val roundedCorner32: CornerBasedShape = RoundedCornerShape(32.dp)
}