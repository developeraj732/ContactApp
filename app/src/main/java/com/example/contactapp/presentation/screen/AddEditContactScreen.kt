package com.example.contactapp.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.contactapp.data.dao.ContactDao
import com.example.contactapp.data.tables.Contact
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.w3c.dom.Text

@Composable
fun AddEditContactScreen(dbObject: ContactDao, navController: NavHostController) {
    var name by remember {
        mutableStateOf("")
    }
    var email by remember {
        mutableStateOf("")
    }
    var phone by remember {
        mutableStateOf("")
    }
    val customCoroutine = rememberCoroutineScope()
    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            maxLines = 1, value = name, onValueChange = {
                name = it
            },
            placeholder = {
                Text(text = "Enter Your Name")
            })
        OutlinedTextField(
            maxLines = 1, value = email, onValueChange = {
                email = it
            },
            placeholder = {
                Text(text = "Enter Your Email")
            })
        OutlinedTextField(
            maxLines = 1, value = phone, onValueChange = {
                phone = it
            },
            placeholder = {
                Text(text = "Enter Your Number")
            })

        Button(onClick = {
            customCoroutine.launch {
                dbObject.saveUpdateContact(
                    Contact(
                        name = name,
                        email = email,
                        number = phone
                    )
                )
                navController.navigateUp()
            }
        }) {
            Text(text = "Save Contact")
        }
    }
}