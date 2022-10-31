package com.argm.rappimovieserika.ui.view.activity

import android.content.Intent
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Observer
import com.argm.rappimovieserika.R
import com.argm.rappimovieserika.databinding.ActivityHome01Binding
import com.argm.rappimovieserika.ui.view.adapter.MovieAdapter
import com.argm.rappimovieserika.ui.viewModel.MovieNowPlayingViewModel
import com.argm.rappimovieserika.ui.viewModel.MoviePopularViewModel
import com.argm.rappimovieserika.ui.viewModel.MovieTopRatedViewModel
import com.argm.rappimovieserika.ui.viewModel.MovieUpcomingViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHome01Binding
    private lateinit var view: View
    private val movieTopRatedViewModel: MovieTopRatedViewModel by viewModels()
    private val movieUpcomingViewModel: MovieUpcomingViewModel by viewModels()
    private val moviePopularViewModel: MoviePopularViewModel by viewModels()
    private val movieNowPlayingViewModel: MovieNowPlayingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHome01Binding.inflate(layoutInflater)
        view = binding.root
        setContentView(view)

        movieTopRatedViewModel.onCreate()
        movieUpcomingViewModel.onCreate()
        movieNowPlayingViewModel.onCreate()
        moviePopularViewModel.onCreate()

        moviePopularViewModel.isLoading.observe(this, Observer{
            binding.progressRecomendadas.isVisible = it
        })

        movieNowPlayingViewModel.isLoading.observe(this, Observer{
            binding.progressRecomendadas.isVisible = it
        })

        movieUpcomingViewModel.isLoading.observe(this, Observer{
            binding.progressEstrenos.isVisible = it
        })

        movieTopRatedViewModel.isLoading.observe(this, Observer{
            binding.progressRated.isVisible = it
        })

        movieTopRatedViewModel.movies.observe(this, Observer {
            binding.rvPopulares.adapter = MovieAdapter(movieTopRatedViewModel.movies.value!!)
        })

        movieUpcomingViewModel.movies.observe(this, Observer {
            binding.rvEstrenos.adapter = MovieAdapter(movieUpcomingViewModel.movies.value!!)
        })

        binding.rgButton.setOnCheckedChangeListener { radioGroup, i ->
            when (radioGroup.checkedRadioButtonId){
                R.id.rbNowPlaying -> {
                    binding.rbNowPlaying.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);
                    binding.rbPopular.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);

                    binding.rbNowPlaying.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    binding.rbPopular.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    movieNowPlayingViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(movieNowPlayingViewModel.movies.value!!)
                    })
                }
                R.id.rbPopular -> {
                    binding.rbNowPlaying.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);
                    binding.rbPopular.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);

                    binding.rbNowPlaying.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    binding.rbPopular.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    moviePopularViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(moviePopularViewModel.movies.value!!)
                    })
                }
                else -> {
                    binding.rbNowPlaying.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);
                    binding.rbPopular.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);

                    binding.rbNowPlaying.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    binding.rbPopular.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    moviePopularViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(moviePopularViewModel.movies.value!!)
                    })
                }
            }
        }
        binding.rgButton.check(binding.rbPopular.id)
    }
}