package kz.rusmen.almaty30tours.model

import androidx.annotation.StringRes

data class Tour(
    val id: Int,
    @StringRes val titleEn: Int,
    @StringRes val titleRu: Int,
    @StringRes val descriptionEn: Int,
    @StringRes val descriptionRu: Int
)