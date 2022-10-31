package com.argm.rappimovieserika.ui.view.adapter

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityOptionsCompat
import androidx.core.view.ViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.argm.rappimovieserika.R
import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.databinding.PosterBinding
import com.argm.rappimovieserika.domain.model.Movie
import com.argm.rappimovieserika.ui.view.activity.DetailActivity
import com.bumptech.glide.Glide

class MovieAdapter(private val movies : List<Movie>): RecyclerView.Adapter<MovieAdapter.MovieViewHolder>(){

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return MovieViewHolder(inflater.inflate(R.layout.poster, parent, false))
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val item = movies[position]
        holder.render(item)
    }

    override fun getItemCount(): Int {
        return movies.size
    }

    class MovieViewHolder(val view: View):RecyclerView.ViewHolder(view) {
        val binding = PosterBinding.bind(view)

        fun render(movie: Movie){
            Glide
                .with(binding.imgPoster.context)
                .load(Constants.URL_PATH_POSTER + movie.poster_path)
                .centerCrop()
                .into(binding.imgPoster)
            binding.imgPoster.setOnClickListener(View.OnClickListener {
                val detail = Intent(binding.imgPoster.context, DetailActivity::class.java)
                detail.putExtra("movie", movie)
                val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                    binding.imgPoster.context as Activity, binding.imgPoster, "imgPoster")
                binding.imgPoster.context.startActivity(detail, options.toBundle())
            })
        }
    }
}