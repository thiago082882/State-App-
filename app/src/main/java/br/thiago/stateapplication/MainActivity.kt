package br.thiago.stateapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.thiago.stateapplication.ui.theme.StateApplicationTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var quantity  by remember {
                mutableIntStateOf(0)

            }

            //    var name by remember { mutableStateOf("") }
            var (name,onNameChange) = remember { mutableStateOf("") }
            var (showData,onShowDataChange) = remember { mutableStateOf(false) }

            StateApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Order(quantity = quantity){
                            quantity += 1
                        }

                        Spacer(modifier = Modifier.size(24.dp))

                        UserData(
                            quantity = quantity,
                            name = name,
                            onNameChange = onNameChange,
                            showData = showData,
                            onShowDataChange= onShowDataChange
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun Order(quantity:Int ,onQuantityChange: () -> Unit) {


    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Avocados ${quantity}")

        Spacer(modifier = Modifier.size(16.dp))

        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Adicionar",
            modifier = Modifier.clickable {
                onQuantityChange()
            }
        )
    }
}

@Composable
fun UserData(
    quantity: Int,
    name: String,
    onNameChange: (String) -> Unit,
    showData: Boolean,
    onShowDataChange: (Boolean) -> Unit

) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        TextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Name") },
            singleLine = true
        )

        Spacer(modifier = Modifier.size(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    onShowDataChange.invoke(true)
                },
                enabled = name.isNotBlank()
            ) {
                Text("Submit")
            }

            Spacer(modifier = Modifier.size(16.dp))

            Button(onClick = {
                onNameChange.invoke("")
                onShowDataChange.invoke(false)
            }, enabled = name.isNotBlank()) {
                Text("Reset")
            }
        }

        if (showData) {
            Spacer(modifier = Modifier.size(16.dp))
        Text(text = "Your order is $quantity avocados and your name is $name")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderPreview() {
    StateApplicationTheme {
        Order(
            quantity = 0,
            onQuantityChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun UserDataPreview() {
    StateApplicationTheme {
        UserData(
            quantity = 0,
            name = "",
            onNameChange = {},
            showData = false,
            onShowDataChange = {}
        )
    }
}