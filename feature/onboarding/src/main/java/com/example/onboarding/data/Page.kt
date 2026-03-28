package com.example.onboarding.data

import androidx.annotation.DrawableRes
import com.example.onboarding.R

data class Page(
    val title : String = "",
    val description : String = "",
    @DrawableRes val image: Int = 0
)


val pageList = listOf<Page>(

    Page(
        "TITANIC",
        "Titanic is a 1997 film about a romance between Jack and Rose aboard the doomed RMS Titanic."
            , R.drawable.image_1
    ),
    Page(
        "MASTER",
        "Master is a 2021 South Indian action-thriller film starring Vijay as a professor who takes on a violent criminal exploiting young people."
        , R.drawable.image_2
    ),
    Page(
        "PADMAAVAT",
        "Padmaavat is a 2018 epic historical drama about Queen Padmavati’s valor and sacrifice to protect her kingdom from the invading Sultan Alauddin Khilji."
        , R.drawable.image_3
    ),

)
