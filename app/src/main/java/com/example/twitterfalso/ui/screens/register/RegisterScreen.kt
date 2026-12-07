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
<<<<<<< Updated upstream
import com.example.twitterfalso.R
=======
>>>>>>> Stashed changes
import com.example.twitterfalso.ui.screens.register.components.FormularioRegistro
import com.example.twitterfalso.ui.utils.AppButton
import com.example.twitterfalso.ui.utils.BackgroundImage
import com.example.twitterfalso.ui.utils.LogoApp

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier
<<<<<<< Updated upstream
){
    Box(
        modifier = modifier
    ){
=======
) {
    Box(
        modifier = modifier
    ) {
>>>>>>> Stashed changes
        BackgroundImage()
        RegisterScreenContent(modifier = Modifier.align(Alignment.Center))
    }
}

@Preview
@Composable
<<<<<<< Updated upstream
fun RegisterScreenPreview(){
=======
fun RegisterScreenPreview() {
>>>>>>> Stashed changes
    RegisterScreen()
}

@Composable
fun RegisterScreenContent(
    modifier: Modifier = Modifier
<<<<<<< Updated upstream
){
=======
) {
>>>>>>> Stashed changes
    Column(
        modifier = modifier,
        //verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
<<<<<<< Updated upstream
        //modifier = Modifier.fillMaxSize()
        //modifier = Modifier.align(Alignment.Center)
=======
        //modifier = modifier.align(Alignment.Center),
        //modifier = Modifier.fillMaxSize()
>>>>>>> Stashed changes
    ) {
        LogoApp()
        FormularioRegistro()
        AppButton(
<<<<<<< Updated upstream
            "Registrar"
        )
    }
}
=======
            "Registrar",
        )
    }
}
>>>>>>> Stashed changes
