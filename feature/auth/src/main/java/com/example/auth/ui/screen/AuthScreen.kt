package com.example.auth.ui.screen

import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.auth.ui.viewmodel.AuthViewModel
import com.example.common.composable.CustomButton
import com.example.common.composable.CustomOutlinedTextField
import com.example.common.ui.theme.NetflixRed
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import com.example.auth.domain.model.request.SignUpDomainRequest
import com.example.auth.ui.state.AuthIntent
import com.example.auth.ui.state.AuthState
import com.example.common.composable.isValidEmail
import com.example.common.composable.isValidPassword


@RequiresApi(Build.VERSION_CODES.FROYO)
@Composable
fun AuthScreen(onSuccessfulLogin: () -> Unit) {
    val authViewModel = hiltViewModel<AuthViewModel>()

    val state by authViewModel.state.collectAsState()
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val isRegisterScreen = remember {
        mutableStateOf(false)
    }

    var name by remember {
        mutableStateOf("")
    }
    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }

    var isEmailValid by remember {
        mutableStateOf(false)
    }

    var isPasswordValid by remember {
        mutableStateOf(false)
    }

    val isButtonEnabled by remember {
        derivedStateOf {
            !isEmailValid && !isPasswordValid && email.isNotEmpty() && password.isNotEmpty() && isValidPassword(
                password
            ) && isValidEmail(email)
        }
    }

    Box(
        modifier = Modifier
        .fillMaxSize(), contentAlignment = Alignment.Center){

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 15.dp)
                .verticalScroll(scrollState)

        ) {
            Icon(
                modifier = Modifier
                .padding(vertical = 15.dp)
                .clickable {

                },
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = if (!isRegisterScreen.value){
                    "Welcome Back"
                } else "Sign Up",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 15.dp
                    ),
                style = MaterialTheme.typography.titleLarge
            )
            if (isRegisterScreen.value){
                Text(
                    "Let's Sign Up Your Account", modifier = Modifier
                    .fillMaxWidth(),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(150.dp))

            if (isRegisterScreen.value){
                CustomOutlinedTextField(
                    onInputTextChange = {
                        name = it
                    },
                    hintText = "Name",
                    placeholderText = "Enter Your Name",
                    modifier = Modifier.fillMaxWidth(),
                    isSingleLine = true,
                    nextFocus = true,
                    isEmailField = true,
                    isError = false
                )
            }
            CustomOutlinedTextField(
                onInputTextChange = {
                    email = it
                },
                hintText = "Email",
                placeholderText = "Enter Your Email",
                modifier = Modifier.fillMaxWidth(),
                isSingleLine = true,
                nextFocus = true,
                isEmailField = true,
                isErrMessage = "Email is required",
                isError = isEmailValid
            )

            CustomOutlinedTextField(
                onInputTextChange = {
                    password = it
                },
                hintText = "Password",
                placeholderText = "Enter Your Password",
                modifier = Modifier.fillMaxWidth(),
                isSingleLine = true,
                nextFocus = true,
                isPasswordField = true,
                isErrMessage = "Password is required",
                isError = isPasswordValid
            )

            if (!isRegisterScreen.value){
                Text(text = "Forget Password",
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            CustomButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (isRegisterScreen.value) {
                        authViewModel.intent.trySend(
                            AuthIntent.SignUp(SignUpDomainRequest(name, email, password))
                        )
                    } else {
                        authViewModel.intent.trySend(
                            AuthIntent.Login(
                                com.example.auth.domain.model.request.LoginDomainRequest(
                                    email,
                                    password
                                )
                            )
                        )
                    }

                }, label = if (isRegisterScreen.value) "Sign Up" else "Login",
                isEnable = isButtonEnabled
            )

            val annotateString = buildAnnotatedString {
                append(if (isRegisterScreen.value) "Already have an account?" else "Don't have account?")
                withStyle(style = SpanStyle(NetflixRed)){
                    append(if (isRegisterScreen.value) "Login" else "Sign Up")
                }
            }

            Text(
                text = annotateString,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        isRegisterScreen.value = !isRegisterScreen.value
                    },
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        HandleAuthState(state, context, onSuccessfulLogin, onSignUpSuccess = { isRegisterScreen.value = false })
    }
}


@Composable
fun HandleAuthState(
    state: AuthState,
    context: Context,
    onSuccessfulLogin: () -> Unit,
    onSignUpSuccess: () -> Unit
){
    val currentState = remember(state) { state }
    var showProgress by remember { mutableStateOf(false) }
    LaunchedEffect(currentState) {
        when(currentState) {
            is AuthState.Idle -> {
                showProgress =  false
            }
            is AuthState.Loading -> {
                showProgress = true
            }
            is AuthState.Error -> {
                showProgress = false
                val error = (currentState as AuthState.Error).error
                Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
            }
            is AuthState.SignUpSuccess -> {
                //onSuccessfulLogin()
                showProgress = false
                val message = (currentState as AuthState.SignUpSuccess).message
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                onSignUpSuccess()
            }

            is AuthState.LoginSuccess -> {
                showProgress = false
                Toast.makeText(context, currentState.message, Toast.LENGTH_SHORT).show()

                onSuccessfulLogin()
            }
        }
    }

    if (showProgress) {
        CircularProgressIndicator()
    }
}

