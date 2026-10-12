package ru.mirea.lotov.retrofitapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;

import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoViewHolder> {

    public interface OnTodoCheckedListener {
        void onCheckedChanged(Todo todo, boolean isChecked);
    }

    private final LayoutInflater layoutInflater;
    private final List<Todo> todos;
    private final OnTodoCheckedListener checkedListener;

    private static final String[] SAMPLE_IMAGES = {
            "https://www.dbooks.org/img/books/164200233Xs.jpg",
            "https://www.dbooks.org/img/books/1098127463s.jpg",
            "https://www.dbooks.org/img/books/1805112015s.jpg",
            "https://www.dbooks.org/img/books/1642002275s.jpg",
            "https://www.dbooks.org/img/books/1642002283s.jpg"
    };

    private boolean useCenterCrop = true;
    private int imageSizePx = 120;

    public TodoAdapter(Context context, List<Todo> todoList, OnTodoCheckedListener checkedListener) {
        this.layoutInflater = LayoutInflater.from(context);
        this.todos = todoList;
        this.checkedListener = checkedListener;
    }

    public void updatePicassoOptions(boolean centerCrop, int sizePx) {
        this.useCenterCrop = centerCrop;
        this.imageSizePx = sizePx;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        Todo todo = todos.get(position);
        holder.textViewTitle.setText(todo.getId() + ". " + todo.getTitle());

        // Сбрасываем старый слушатель перед setChecked, чтобы при прокрутке не уходили лишние PUT-запросы
        holder.checkBoxCompleted.setOnCheckedChangeListener(null);
        holder.checkBoxCompleted.setChecked(Boolean.TRUE.equals(todo.getCompleted()));
        holder.checkBoxCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
            todo.setCompleted(isChecked);
            if (checkedListener != null) {
                checkedListener.onCheckedChanged(todo, isChecked);
            }
        });

        String imageUrl = SAMPLE_IMAGES[position % SAMPLE_IMAGES.length];
        RequestCreator request = Picasso.get()
                .load(imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .resize(imageSizePx, imageSizePx);

        if (useCenterCrop) {
            request.centerCrop();
        } else {
            request.centerInside();
        }
        request.into(holder.imageViewTodo);
    }

    @Override
    public int getItemCount() {
        return todos.size();
    }
}
