package com.sveri.patrollingproject;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Base64;

public class ReportViewAdapter extends RecyclerView.Adapter<ReportViewAdapter.ReportViewHolder> {
    private ArrayList<Model> mlist;
    private Context context;

    public ReportViewAdapter(Context context, ArrayList<Model> mlist) {
        this.mlist = mlist;
        this.context = context;
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.details, parent, false);
        return new ReportViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        Model detailsModel = mlist.get(position);
        holder.bakkal.setText(detailsModel.getBukkelNo());
        holder.post.setText(detailsModel.getPost());
        holder.date.setText(detailsModel.getDate());
        holder.time.setText(detailsModel.getTime());
        holder.regular.setText(detailsModel.getRegAct());
        holder.special.setText(detailsModel.getSpAct());
        holder.location.setText(detailsModel.getLocation());
        byte[] decodedString = Base64.getDecoder().decode(detailsModel.getPhoto());
        Bitmap bitmap = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);

        // Set Bitmap to ImageView
        holder.imageView.setImageBitmap(bitmap);


    }


    @Override
    public int getItemCount() {
        return mlist.size();
    }

    public void setData(ArrayList<Model> data) {
        this.mlist.clear();
        this.mlist.addAll(data);
        notifyDataSetChanged();
    }

    static class ReportViewHolder extends RecyclerView.ViewHolder {
        private TextView bakkal, post, date, time, regular, special, location;
        ImageView imageView;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            bakkal = itemView.findViewById(R.id.bkNo);
            post = itemView.findViewById(R.id.post);
            date = itemView.findViewById(R.id.date);
            time = itemView.findViewById(R.id.time);
            regular = itemView.findViewById(R.id.regAct);
            special = itemView.findViewById(R.id.spAct);
            location = itemView.findViewById(R.id.location);
            //imageView=itemView.findViewById(R.id.imgview);
            imageView=itemView.findViewById(R.id.imgview);
        }
    }
}
