package com.argm.rappimovieserika.domain.usercase
import com.argm.rappimovieserika.data.offline.entity.toDataBase
import com.argm.rappimovieserika.data.repository.GeneroRepository
import com.argm.rappimovieserika.domain.model.Genero
import javax.inject.Inject

class GeneroCU @Inject constructor(private val repository : GeneroRepository) {
    suspend operator fun invoke(): List<Genero> {
        val items = repository.getGenresFromApi()
        return if (items.isNotEmpty()){
            repository.removeGenresDB(items.map { it.toDataBase() })
            repository.insertGenresDB(items.map { it.toDataBase() })
            items
        }else{
            repository.getGenresFromDB()
        }
    }
}
