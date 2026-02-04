package com.example.movino.SearchBar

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import com.example.movino.Home.UI.MovieList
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
//    val isLoading by viewModel.isLoading.collectAsState()
//val listState= rememberLazyListState()

//    LaunchedEffect(input) {
//        viewModel.searchQuery(input)
//    }
//    LaunchedEffect(listState) {
//        snapshotFlow { listState.layoutInfo }.
//            collect {
//                layoutInfo ->
//                val lastVisibleItem=layoutInfo.visibleItemsInfo.lastOrNull()
//                if (lastVisibleItem!=null){
//                    val lastIndex=lastVisibleItem.index
//                    val totalItems=layoutInfo.totalItemsCount
//
//                    if(lastIndex>=totalItems-5&&!isLoading){
//                        viewModel.loadMore()
//                    }
//                }
//
//            }
//        viewModel.searchQuery(input)
//    }



    LaunchedEffect(state) {
        if (state is ApiState.Failure) {
            snackbarManager.showError(
                errorType = ErrorType.CustomError(
                    state.errorMessage
                ),
                retryAction = { viewModel.retrySearch()}
            )
        }
    }
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 40.dp)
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
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        TextField(
            value = input,
            onValueChange = { newValue->input = newValue
                            viewModel.searchQuery((newValue))},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.Search)) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                disabledContainerColor = MaterialTheme.colorScheme.surface,
            ),

            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.leading_home),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(24.dp)
                )
            }
        )


        when (val currentState = state) {
            is ApiState.Loading -> {
               CircularProgressIndicator()
            }

            is ApiState.Success -> {
                if (input.isEmpty()) {


                    // اگر تکست فیلد خالی است، چیزی نمایش نده
                    Box(modifier = Modifier.fillMaxSize()) {
                        Text("List is empty :)")
                        // خالی - یا می‌توانید پیام خوش‌آمد بگذارید
                    }
                } else if (currentState.data.isEmpty() && input.length >= 3) {
                    // جستجو شد اما نتیجه‌ای نبو
//                    EmptyResultsMessage()
                    Text("not found :)")

                } else if (currentState.data.isNotEmpty()) {
                    // نمایش نتایج

                    MovieList(
                        currentState.data,
                        navController,
                        onLoadMore = { viewModel.loadNextPage()},
                        isPaginating = isPaginating
                    )
                }
            }

            is ApiState.Failure -> {
                currentState.errorMessage
                snackbarManager.showError(
                    errorType = ErrorType.CustomError(
                        state.errorMessage
                    ),
                    retryAction = { viewModel.retrySearch()}
                )
            }
        }
    }


}


