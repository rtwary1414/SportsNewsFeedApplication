package com.example.sportsnewsfeed.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.models.NewsItem;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(NewsItem item);
    }

    private List<NewsItem> newsList;
    private OnItemClickListener listener;
    private boolean isFeatured;

    public NewsAdapter(List<NewsItem> newsList, OnItemClickListener listener, boolean isFeatured) {
        this.newsList = newsList;
        this.listener = listener;
        this.isFeatured = isFeatured;
    }

    @Override
    public int getItemViewType(int position) {
        return isFeatured ? 1 : 2;
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = viewType == 1 ? R.layout.item_featured_news : R.layout.item_news;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        NewsItem item = newsList.get(position);

        holder.newsTitle.setText(item.getTitle());
        holder.newsImage.setImageResource(item.getImageResId());

        if (holder.newsDescription != null) {
            holder.newsDescription.setText(item.getDescription());
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    public void updateList(List<NewsItem> updatedList) {
        this.newsList = updatedList;
        notifyDataSetChanged();
    }

    static class NewsViewHolder extends RecyclerView.ViewHolder {
        ImageView newsImage;
        TextView newsTitle;
        TextView newsDescription;

        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            newsImage = itemView.findViewById(R.id.newsImage);
            newsTitle = itemView.findViewById(R.id.newsTitle);
            newsDescription = itemView.findViewById(R.id.newsDescription);
        }
    }
}