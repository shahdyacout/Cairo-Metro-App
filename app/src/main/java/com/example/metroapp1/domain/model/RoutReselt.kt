package domain.model

import domain.model.Stations

sealed  class RoutResult {

    data class Success (
        val stations: List<Stations>,
        val fare :Int,
        val time : Int
    ): RoutResult ()
    data class Error (
        val message : String
    ): RoutResult()
}




