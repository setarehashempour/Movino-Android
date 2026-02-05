package com.example.movino.SearchBar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.R
import com.example.movino.error.ErrorType
import com.example.movino.error.SnackbarManager
import com.example.movino.splash.Home

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: SearchViewModel = viewModel(),
    snackbarManager: SnackbarManager
) {
    var input by remember { mutableStateOf("") }
    val state = viewModel.state.collectAsStateWithLifecycle().value
    val isPaginating by viewModel.isPaginating.collectAsStateWithLifecycle()
    val colors = MaterialTheme.colorScheme
    var isLoading = viewModel.isLoading.collectAsStateWithLifecycle()


    LaunchedEffect(state) {
        if (state is ApiState.Failure) {
            snackbarManager.showError(
                errorType = ErrorType.CustomError(
                    state.errorMessage
                ),
                retryAction = { viewModel.retrySearch() }
            )
        }
    }

    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(horizontal = 20.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.fillMaxWidth()
        ) {
            Icon(
                painter = painterResource(id = R.drawable.back_detail),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        navController.navigate(Home)
                    }

            )
            Text(
                text = stringResource(R.string.Search),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onBackground,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = input,
            onValueChange = { newValue ->
                input = newValue
                viewModel.searchQuery((newValue))
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    stringResource(R.string.Search),
                    color = colors.onBackground
                )
            },
            trailingIcon = {
                if (isLoading.value) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp), strokeWidth = 2.dp
                    )


                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                disabledContainerColor = MaterialTheme.colorScheme.surface,
            ),

            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.leading_home),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(24.dp)

                )
            }


        )
        Spacer(modifier = Modifier.height(20.dp))


        when (val currentState = state) {
            is ApiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.padding(
                        start = 50.dp,
                        end = 50.dp,
                        top = 300.dp,
                        bottom = 50.dp
                    )
                )

            }

            is ApiState.Success -> {

                if (input.isEmpty()) {


                    Box(modifier = Modifier.fillMaxSize()) {


                    }
                } else if (currentState.data.isEmpty() && input.length >= 3) {
                    SearchNotResultBox()


                } else if (currentState.data.isNotEmpty()) {


                    SearchMovieList(
                        currentState.data,
                        navController,
                        onLoadMore = { viewModel.loadNextPage() },
                        isPaginating = isPaginating
                    )
                }
            }

            is ApiState.Failure -> {
                currentState.errorMessage
                SearchErrorBox()
            }
        }
    }
}




@Composable
fun SearchErrorBox(
    modifier: Modifier = Modifier,

    ) {
    val colors = MaterialTheme.colorScheme
    Spacer(modifier = Modifier.width(20.dp))
    Row(
        modifier = modifier

            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Absolute.Center

    ) {

        Icon(
            painter = painterResource(id = R.drawable.ic_error),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .height(48.dp)
                .width(48.dp)

        )


        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.something_went_wrong),
                style = MaterialTheme.typography.labelLarge,
                color = colors.onBackground
//                , fontStyle = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = stringResource(R.string.please_try_again),
                style = MaterialTheme.typography.bodySmall,
                color = colors.onBackground
            )
        }
    }
}

@Composable
fun SearchNotResultBox(
    modifier: Modifier = Modifier,

    ) {
    val colors = MaterialTheme.colorScheme
    Spacer(modifier = Modifier.width(20.dp))

        Row(
            modifier = modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .height(48.dp)
                    .width(48.dp)

            )


            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.No_result_found),
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.onBackground

                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.try_a_different_search_term),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onBackground
                )
            }
        }
    }


