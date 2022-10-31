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
import com.argm.rappimovieserika.ui.viewModel.MovieYearViewModel
import com.argm.rappimovieserika.ui.viewModel.MovieLanguageViewModel
import com.argm.rappimovieserika.ui.viewModel.MovieTopRatedViewModel
import com.argm.rappimovieserika.ui.viewModel.MovieUpcomingViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHome01Binding
    private lateinit var view: View
    private val movieTopRatedViewModel: MovieTopRatedViewModel by viewModels()
    private val movieUpcomingViewModel: MovieUpcomingViewModel by viewModels()
    private val movieLanguageViewModel: MovieLanguageViewModel by viewModels()
    private val movieYearViewModel: MovieYearViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHome01Binding.inflate(layoutInflater)
        view = binding.root
        setContentView(view)

        movieTopRatedViewModel.onCreate()
        movieUpcomingViewModel.onCreate()
        movieYearViewModel.onCreate()
        movieLanguageViewModel.onCreate()

        movieLanguageViewModel.isLoading.observe(this, Observer{
            binding.progressRecomendadas.isVisible = it
        })

        movieYearViewModel.isLoading.observe(this, Observer{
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
                R.id.rbYear -> {
                    binding.rbYear.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);
                    binding.rbLanguage.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);

                    binding.rbYear.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    binding.rbLanguage.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    movieYearViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(movieYearViewModel.movies.value!!)
                    })
                }
                R.id.rbLanguage -> {
                    binding.rbYear.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);
                    binding.rbLanguage.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);

                    binding.rbYear.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    binding.rbLanguage.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    movieLanguageViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(movieLanguageViewModel.movies.value!!)
                    })
                }
                else -> {
                    binding.rbYear.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);
                    binding.rbLanguage.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);

                    binding.rbYear.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    binding.rbLanguage.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    movieLanguageViewModel.movies.observe(this, Observer {
                        binding.rvRecomendadas.adapter = MovieAdapter(movieLanguageViewModel.movies.value!!)
                    })
                }
            }
        }
        binding.rgButton.check(binding.rbLanguage.id)
    }
}