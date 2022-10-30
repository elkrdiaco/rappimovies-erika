package com.argm.rappimovieserika.ui.view.activity

import android.content.Intent
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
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
    private val movieTopRatedViewModel: MovieTopRatedViewModel by viewModels()
    private val movieUpcomingViewModel: MovieUpcomingViewModel by viewModels()
    private val moviePopularViewModel: MoviePopularViewModel by viewModels()
    private val movieNowPlayingViewModel: MovieNowPlayingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHome01Binding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.rgButton.setOnCheckedChangeListener { radioGroup, i ->

        }

        movieTopRatedViewModel.onCreate()
        movieUpcomingViewModel.onCreate()
        movieNowPlayingViewModel.onCreate()
        moviePopularViewModel.onCreate()

        movieTopRatedViewModel.movies.observe(this, Observer {
            binding.rvPopulares.adapter = MovieAdapter(movieTopRatedViewModel.movies.value!!)
        })

        movieUpcomingViewModel.movies.observe(this, Observer {
            binding.rvEstrenos.adapter = MovieAdapter(movieUpcomingViewModel.movies.value!!)
        })


    }
}