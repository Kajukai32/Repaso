package com.arturojas32.repaso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.advanced.MyDerivateStateExample
import com.arturojas32.repaso.advanced.MyInteractionSource
import com.arturojas32.repaso.advanced.MyLaunchedEffect
import com.arturojas32.repaso.components.MyBadgeBox
import com.arturojas32.repaso.components.MyCards
import com.arturojas32.repaso.components.MyCustomDialog
import com.arturojas32.repaso.components.MyDateDialog
import com.arturojas32.repaso.components.MyDialogs
import com.arturojas32.repaso.components.MyDivider
import com.arturojas32.repaso.components.MyElevatedCard
import com.arturojas32.repaso.components.MyFAB
import com.arturojas32.repaso.components.MyModalDrawer
import com.arturojas32.repaso.components.MyNavigationBar
import com.arturojas32.repaso.components.MyTimePicker
import com.arturojas32.repaso.components.MyTopAppBar
import com.arturojas32.repaso.data.PokemonCombat
import com.arturojas32.repaso.ui.theme.Blue
import com.arturojas32.repaso.ui.theme.RepasoTheme
import com.arturojas32.repaso.ui.theme.White
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RepasoTheme {

                val snackBarHostState = remember { SnackbarHostState() }
                var showBottomBar by remember { mutableStateOf(true) }
                var showTimePicker by remember { mutableStateOf(false) }
                var showDialog by remember { mutableStateOf(false) }
                var showInteractionSourceExample by remember { mutableStateOf(false) }
                var showCustomDialog by remember { mutableStateOf(false) }
                var showDateDialog by remember { mutableStateOf(false) }
                var backgroundBoxColor by remember { mutableStateOf(true) }
                val scope = rememberCoroutineScope()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val onSelectedItemLambda: () -> Unit = { scope.launch { drawerState.close() } }

                MyModalDrawer(
                    drawerState = drawerState,
                    onSelectedItem = { onSelectedItemLambda() }) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = { MyTopAppBar(onIconNavSeleceted = { scope.launch { drawerState.open() } }) },
                        snackbarHost = { SnackbarHost(hostState = snackBarHostState) },
                        floatingActionButton = {
                            MyFAB(onButtonClick = {
                                showBottomBar = !showBottomBar
                            })
                        },
                        floatingActionButtonPosition = FabPosition.End,
                        bottomBar = {
                            if (showBottomBar) {
                                MyNavigationBar()
                            }
                        }
                    ) { innerPadding ->

                        Box(
                            modifier = Modifier
                                .padding(paddingValues = innerPadding)
                                .fillMaxSize()
                                .background(
                                    color = if (backgroundBoxColor) {
                                        Blue
                                    } else {
                                        White
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(horizontal = 16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Spacer(modifier = Modifier.height(8.dp))
                                MyDerivateStateExample(modifier = Modifier)
                                Button(
                                    onClick = {
                                        backgroundBoxColor = !backgroundBoxColor
                                        scope.launch {
                                            val result = snackBarHostState.showSnackbar(
                                                message = "He dicho.. hola :)",
                                                actionLabel = "Deshacer",
                                                duration = SnackbarDuration.Short
                                            )
                                            if (result == SnackbarResult.ActionPerformed) {
                                                //entra al if solo si pulso deshacer
                                                backgroundBoxColor = !backgroundBoxColor

                                            } else {

                                                //el snackbar desaparecio sin que se haya pulsado el label
                                            }

                                        }
                                    }
                                ) {
                                    Text(text = "Hola")
                                }

                                MyDivider()
                                MyCards(
                                    modifier = Modifier,
                                    onCardClick = { showInteractionSourceExample = true })

                                if (showInteractionSourceExample) {
                                    MyInteractionSource(
                                        modifier = Modifier,
                                        onModifiedClick = { showInteractionSourceExample = false }
                                    )
                                }
                                MyDivider()
//                                MyElevatedCard(modifier = Modifier)
                                MyLaunchedEffect(modifier = Modifier, onFinishCounter = { })
                                MyDivider()
                                MyBadgeBox(modifier = Modifier)
                                MyDivider()
                                Button(modifier = Modifier, onClick = { showDialog = true }) {
                                    Text(text = "call destructive action dialog")
                                }
                                if (showDialog) {
                                    MyDialogs(
                                        modifier = Modifier.padding(innerPadding),
                                        onCloseDialog = { showDialog = false })
                                }
                                MyDivider()
                                Button(onClick = { showDateDialog = true }) {
                                    Text("show Date Picker dialog")
                                }
                                if (showDateDialog) {
                                    MyDateDialog(onCloseDateDialogClick = {
                                        showDateDialog = !showDateDialog
                                    })
                                }
                                MyDivider()
                                Button(onClick = { showTimePicker = true }) {
                                    Text("show Time Picker dialog")
                                }
                                if (showTimePicker) {
                                    MyTimePicker(modifier = Modifier, onDismissClick = {
                                        showTimePicker = !showTimePicker
                                    })
                                }
                                MyDivider()
                                Button(onClick = { showCustomDialog = true }) {
                                    Text(text = " show custom dialog")
                                }
                                if (showCustomDialog) {
                                    MyCustomDialog(
                                        combat = PokemonCombat(
                                            pokemonA = "Venusaur",
                                            pokemonB = "Blastoise"
                                        ),
                                        showDialog = true,
                                        onDismissDialog = { showCustomDialog = false }
                                    )
                                }
                            }


                        }
                    }

                }

            }
        }
    }
}
////                    MyImageFromNetwork(modifier = Modifier.padding(innerPadding))
////                    MyImages(modifier = Modifier.padding(innerPadding))
////                    MyProgressBar(modifier = Modifier.padding(innerPadding))
////                    MyProgressAdvanceBar(modifier = Modifier.padding(innerPadding))
////                    MyProgressAdvanceBarAnimated(modifier = Modifier.padding(innerPadding))
////                    MySwitch(modifier = Modifier.padding(innerPadding))
////                    MyCheckBox(modifier = Modifier.padding(innerPadding))
////                    ParentCheckBoxes(modifier = Modifier.padding(innerPadding))
////                    TriStateCheckBox(modifier = Modifier.padding(innerPadding))
////                    MyRadioButton(modifier = Modifier.padding(innerPadding))
////                    MyRadioButtonGroup(modifier = Modifier.padding(innerPadding))
////                    Sliders(modifier = Modifier.padding(innerPadding))
////                    MySliderAdvance(modifier = Modifier.padding(innerPadding))
////                    MyRangeSlider(modifier = Modifier.padding(innerPadding))
////                    MyDropDownItem(modifier = Modifier.padding(innerPadding))
////                    MyDropDownMenu(modifier = Modifier.padding(innerPadding))
//                    MyExposedDropDownMenu(modifier = Modifier.padding(innerPadding))
