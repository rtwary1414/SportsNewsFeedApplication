package com.example.sportsnewsfeed.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsfeed.MainActivity;
import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.adapters.NewsAdapter;
import com.example.sportsnewsfeed.models.NewsItem;
import com.example.sportsnewsfeed.utils.BookmarkManager;

import java.util.List;

public class BookmarksFragment extends Fragment {

    public BookmarksFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        Button backBtn = view.findViewById(R.id.backBtn);
        TextView emptyText = view.findViewById(R.id.emptyText);
        RecyclerView bookmarkRecyclerView = view.findViewById(R.id.bookmarkRecyclerView);

        backBtn.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().popBackStack()
        );

        bookmarkRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<NewsItem> bookmarkList = BookmarkManager.getBookmarks(requireContext());

        if (bookmarkList.isEmpty()) {
            emptyText.setVisibility(View.VISIBLE);
        }

        NewsAdapter adapter = new NewsAdapter(bookmarkList, item -> {
            DetailFragment detailFragment = new DetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("newsItem", item);
            detailFragment.setArguments(bundle);

            ((MainActivity) requireActivity()).loadFragment(detailFragment, true);
        }, false);

        bookmarkRecyclerView.setAdapter(adapter);

        return view;
    }
}