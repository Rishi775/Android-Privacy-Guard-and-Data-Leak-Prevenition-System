
package com.example.privacyguard.database;

import android.content.Context;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context){
        super(context,"PrivacyDB",null,1);
    }

    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE history(id INTEGER PRIMARY KEY, url TEXT)");
    }

    public void onUpgrade(SQLiteDatabase db,int oldV,int newV){}
}
