package com.evanthai.insuranceappversion1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.evanthai.insuranceappversion1.models.DetailModel;

import java.lang.invoke.LambdaConversionException;
import java.util.ArrayList;


public class CardViewDetail extends RecyclerView.Adapter<CardViewDetail.CardHolder> {
     private ArrayList<DetailModel> detailModelList;
    private Context context;

    public CardViewDetail(ArrayList<DetailModel> detailModelList, Context context) {
        this.detailModelList = detailModelList;
        this.context = context;
    }

    @NonNull
    @Override
    public CardViewDetail.CardHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_card, parent, false);

        return new CardHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewDetail.CardHolder holder, int position) {
        DetailModel model = detailModelList.get(position);
        holder.setDetails(model);
    }

    @Override
    public int getItemCount() {
        return detailModelList.size();
    }

    class CardHolder extends  RecyclerView.ViewHolder{
        private TextView tvDateTransaction, tvAmountTrans;


        CardHolder(View view) {
            super(view);
            tvDateTransaction = view.findViewById(R.id.tvDateTrans);
            tvAmountTrans = view.findViewById(R.id.tvAmountTrans);

        }
        void setDetails(DetailModel model){
            tvDateTransaction.setText(model.getDate_transaction());
            tvAmountTrans.setText("$ "+model.getAmount_transaction());
        }
    }
}
