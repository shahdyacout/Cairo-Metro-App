package di

import android.content.Context
import com.example.metroapp1.data.data_source.UserDataSource
import com.example.metroapp1.presentation.MetroViewModel
import data.data_source.MetroJsonDataSource
import data.repo.MetroRepositoryImpl
import domain.usecases.*

object AppModule {

    fun provideViewModel(context: Context): MetroViewModel {
        val dataSource = MetroJsonDataSource(context)
        val repository = MetroRepositoryImpl(dataSource)
        val userDataSource = UserDataSource(context)

        val fare = CalculateFareUseCase()
        val time = CalculateTimeUseCase(repository)
        val bfsUseCase = BFSUseCase()

        val findRoute = FindRouteUseCase(repository, fare, time, bfsUseCase)
        val getFirstStationUseCase = GetFirstStationUseCase(repository)
        val getLastStationUseCase = GetLastStationUseCase(repository)
        val direction = GetDirectionUseCase(getFirstStationUseCase, getLastStationUseCase)

        return MetroViewModel(findRoute, direction, userDataSource)
    }
}