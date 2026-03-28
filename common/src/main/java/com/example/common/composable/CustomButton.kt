package com.example.common.composable

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.common.ui.theme.NetflixLightGray
import com.example.common.ui.theme.NetflixRed


@Composable
fun CustomButton(
    modifier: Modifier = Modifier,
    label: String = "Done",
    labelColor: Color = Color.White,
    onClick: () -> Unit,
    border: Boolean = false,
    borderStrokeWidth: Int? = 1,
    borderColor: Color = Color.White,
    buttonColor: Color = NetflixRed,
    disabledButtonColor: Color = NetflixLightGray,
    disabledButtonTextColor: Color = Color.Black,
    icon: @Composable (() -> Unit)? = null,
    iconColor: Color = Color.White,
    iconPadding: Int = 0,
    buttonShape: RoundedCornerShape = RoundedCornerShape(8.dp),
    textStyle: TextStyle = MaterialTheme.typography.labelLarge,
    isEnable: Boolean = true
) {
    Button(
        modifier = modifier,
        onClick = { onClick() },
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = buttonColor,
            contentColor = labelColor,
            disabledContainerColor = disabledButtonColor,
            disabledContentColor = disabledButtonTextColor
        ),
        shape = buttonShape,
        enabled = isEnable

    ) {
        Text(text = label, style = textStyle)
    }
}
