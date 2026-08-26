package com.example.twitterfalso.ui.screens.register

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.twitterfalso.R
import com.example.twitterfalso.ui.screens.register.components.FormularioRegistro
import com.example.twitterfalso.ui.utils.AppButton
import com.example.twitterfalso.ui.utils.BackgroundImage
import com.example.twitterfalso.ui.utils.LogoApp

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
    ){
        BackgroundImage()
        RegisterScreenContent(modifier = Modifier.align(Alignment.Center))
    }
}

@Preview
@Composable
fun RegisterScreenPreview(){
    RegisterScreen()
}

@Composable
fun RegisterScreenContent(
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier,
        //verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        //modifier = Modifier.fillMaxSize()
        //modifier = Modifier.align(Alignment.Center)
    ) {
        LogoApp()
        FormularioRegistro()
        AppButton(
            "Registrar"
        )
    }
}