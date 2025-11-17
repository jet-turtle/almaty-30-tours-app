package kz.rusmen.almaty30tours.data

import kz.rusmen.almaty30tours.R
import kz.rusmen.almaty30tours.model.Tour

class DataSource() {

    fun loadToursList(): List<Tour> {
        return listOf(
            Tour(1, R.string.title_en_1, R.string.title_ru_1, R.string.description_en_1, R.string.description_ru_1),
            Tour(2, R.string.title_en_2, R.string.title_ru_2, R.string.description_en_2, R.string.description_ru_2),
            Tour(3, R.string.title_en_3, R.string.title_ru_3, R.string.description_en_3, R.string.description_ru_3),
            Tour(4, R.string.title_en_4, R.string.title_ru_4, R.string.description_en_4, R.string.description_ru_4),
            Tour(5, R.string.title_en_5, R.string.title_ru_5, R.string.description_en_5, R.string.description_ru_5),
            Tour(6, R.string.title_en_6, R.string.title_ru_6, R.string.description_en_6, R.string.description_ru_6),
            Tour(7, R.string.title_en_7, R.string.title_ru_7, R.string.description_en_7, R.string.description_ru_7),
            Tour(8, R.string.title_en_8, R.string.title_ru_8, R.string.description_en_8, R.string.description_ru_8),
            Tour(9, R.string.title_en_9, R.string.title_ru_9, R.string.description_en_9, R.string.description_ru_9),
            Tour(10, R.string.title_en_10, R.string.title_ru_10, R.string.description_en_10, R.string.description_ru_10),
            Tour(11, R.string.title_en_11, R.string.title_ru_11, R.string.description_en_11, R.string.description_ru_11),
            Tour(12, R.string.title_en_12, R.string.title_ru_12, R.string.description_en_12, R.string.description_ru_12),
            Tour(13, R.string.title_en_13, R.string.title_ru_13, R.string.description_en_13, R.string.description_ru_13),
            Tour(14, R.string.title_en_14, R.string.title_ru_14, R.string.description_en_14, R.string.description_ru_14),
            Tour(15, R.string.title_en_15, R.string.title_ru_15, R.string.description_en_15, R.string.description_ru_15),
            Tour(16, R.string.title_en_16, R.string.title_ru_16, R.string.description_en_16, R.string.description_ru_16),
            Tour(17, R.string.title_en_17, R.string.title_ru_17, R.string.description_en_17, R.string.description_ru_17),
            Tour(18, R.string.title_en_18, R.string.title_ru_18, R.string.description_en_18, R.string.description_ru_18),
            Tour(19, R.string.title_en_19, R.string.title_ru_19, R.string.description_en_19, R.string.description_ru_19),
            Tour(20, R.string.title_en_20, R.string.title_ru_20, R.string.description_en_20, R.string.description_ru_20),
            Tour(21, R.string.title_en_21, R.string.title_ru_21, R.string.description_en_21, R.string.description_ru_21),
            Tour(22, R.string.title_en_22, R.string.title_ru_22, R.string.description_en_22, R.string.description_ru_22),
            Tour(23, R.string.title_en_23, R.string.title_ru_23, R.string.description_en_23, R.string.description_ru_23),
            Tour(24, R.string.title_en_24, R.string.title_ru_24, R.string.description_en_24, R.string.description_ru_24),
            Tour(25, R.string.title_en_25, R.string.title_ru_25, R.string.description_en_25, R.string.description_ru_25),
            Tour(26, R.string.title_en_26, R.string.title_ru_26, R.string.description_en_26, R.string.description_ru_26),
            Tour(27, R.string.title_en_27, R.string.title_ru_27, R.string.description_en_27, R.string.description_ru_27),
            Tour(28, R.string.title_en_28, R.string.title_ru_28, R.string.description_en_28, R.string.description_ru_28),
            Tour(29, R.string.title_en_29, R.string.title_ru_29, R.string.description_en_29, R.string.description_ru_29),
            Tour(30, R.string.title_en_30, R.string.title_ru_30, R.string.description_en_30, R.string.description_ru_30)
        )
    }

    fun loadImagesMap(): Map<Int, List<Int>> {
        return mapOf(
            1 to listOf(R.drawable.tour1_1, R.drawable.tour1_2, R.drawable.tour1_3, R.drawable.tour1_4),
            2 to listOf(R.drawable.tour2_1, R.drawable.tour2_2, R.drawable.tour2_3),
            3 to listOf(R.drawable.tour3_1, R.drawable.tour3_2),
            4 to listOf(R.drawable.tour4_1, R.drawable.tour4_2, R.drawable.tour4_3),
            5 to listOf(R.drawable.tour5_1, R.drawable.tour5_2, R.drawable.tour5_3),
            6 to listOf(R.drawable.tour6_1, R.drawable.tour6_2, R.drawable.tour6_3),
            7 to listOf(R.drawable.tour7_1, R.drawable.tour7_2, R.drawable.tour7_3),
            8 to listOf(R.drawable.tour8_1, R.drawable.tour8_2, R.drawable.tour8_3),
            9 to listOf(R.drawable.tour9_1, R.drawable.tour9_2),
            10 to listOf(R.drawable.tour10_1, R.drawable.tour10_2),
            11 to listOf(R.drawable.tour11_1, R.drawable.tour11_2, R.drawable.tour11_3),
            12 to listOf(R.drawable.tour12_1, R.drawable.tour12_2, R.drawable.tour12_3),
            13 to listOf(R.drawable.tour13_1, R.drawable.tour13_2, R.drawable.tour13_3),
            14 to listOf(R.drawable.tour14_1, R.drawable.tour14_2, R.drawable.tour14_3),
            15 to listOf(R.drawable.tour15_1, R.drawable.tour15_2, R.drawable.tour15_3),
            16 to listOf(R.drawable.tour16_1, R.drawable.tour16_2, R.drawable.tour16_3),
            17 to listOf(R.drawable.tour17_1, R.drawable.tour17_2, R.drawable.tour17_3),
            18 to listOf(R.drawable.tour18_1, R.drawable.tour18_2),
            19 to listOf(R.drawable.tour19_1, R.drawable.tour19_2, R.drawable.tour19_3),
            20 to listOf(R.drawable.tour20_1, R.drawable.tour20_2, R.drawable.tour20_3),
            21 to listOf(R.drawable.tour21_1, R.drawable.tour21_2),
            22 to listOf(R.drawable.tour22_1, R.drawable.tour22_2, R.drawable.tour22_3),
            23 to listOf(R.drawable.tour23_1, R.drawable.tour23_2, R.drawable.tour23_3),
            24 to listOf(R.drawable.tour24_1, R.drawable.tour24_2, R.drawable.tour24_3),
            25 to listOf(R.drawable.tour25_1, R.drawable.tour25_2, R.drawable.tour25_3),
            26 to listOf(R.drawable.tour26_1, R.drawable.tour26_2, R.drawable.tour26_3),
            27 to listOf(R.drawable.tour27_1, R.drawable.tour27_2, R.drawable.tour27_3),
            28 to listOf(R.drawable.tour28_1, R.drawable.tour28_2),
            29 to listOf(R.drawable.tour29_1, R.drawable.tour29_2, R.drawable.tour29_3),
            30 to listOf(R.drawable.tour30_1, R.drawable.tour30_2, R.drawable.tour30_3)
        )
    }
}
