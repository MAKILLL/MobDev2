package ru.mirea.lotov.recyclerviewapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class EventViewHolder extends RecyclerView.ViewHolder {
    private final ImageView imageView;
    private final TextView titleView;
    private final TextView descView;

    public EventViewHolder(@NonNull View itemView) {
        super(itemView);
        this.imageView = itemView.findViewById(R.id.imageViewEvent);
        this.titleView = itemView.findViewById(R.id.textViewEventTitle);
        this.descView = itemView.findViewById(R.id.textViewEventDesc);
    }

    public ImageView getImageView() { return imageView; }
    public TextView getTitleView() { return titleView; }
    public TextView getDescView() { return descView; }
}
