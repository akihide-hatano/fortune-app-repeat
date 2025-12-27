package com.omikuji.repeat.domain;

//おみくじ1枚を表すだけの値オブジェクト
public class Fortune {
    private final String name;
    private final String message;
    private final String luckyColor;
    private final String luckyItem;

    public Fortune(String name,String message,String luckyColor,String luckyItem){
        this.name = name;
        this.message = message;
        this.luckyColor = luckyColor;
        this.luckyItem = luckyItem;
    }

    public String getName(){
        return name;
    }

    public String getMessage(){
        return message;
    }

    public String getColor(){
        return luckyColor;
    }

    public String getLuckyItem(){
        return luckyItem;
    }

    public String label(){
        return String.format( "【%s】%s (ラッキーカラー: %s / ラッキーアイテム: %s)",name,message,luckyColor,luckyItem);
    }
}