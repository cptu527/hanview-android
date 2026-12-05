package com.moa.planner;
import android.content.*;import android.widget.*;import android.graphics.Paint;import org.json.*;import java.util.*;
public class TodoWidgetService extends RemoteViewsService {
 public RemoteViewsFactory onGetViewFactory(Intent intent){return new Factory(getApplicationContext());}
 static class Item {String order,id,title,client,status;Item(JSONObject o,JSONObject t){order=o.optString("id");id=t.optString("id");title=t.optString("title");client=o.optString("client");status=t.optString("status");}}
 static class Factory implements RemoteViewsFactory{
 final Context c;final ArrayList<Item> items=new ArrayList<>();int accent;boolean dark;
 Factory(Context c){this.c=c;} public void onCreate(){onDataSetChanged();}public void onDestroy(){items.clear();}
 public void onDataSetChanged(){items.clear();JSONObject s=StateStore.state(c);accent=StateStore.accent(s);dark="dark".equals(s.optString("theme"));JSONArray os=s.optJSONArray("orders");if(os!=null)for(int i=0;i<os.length();i++){JSONObject o=os.optJSONObject(i);JSONArray ts=o==null?null:o.optJSONArray("tasks");if(ts!=null)for(int j=0;j<ts.length();j++){JSONObject t=ts.optJSONObject(j);if(t!=null)items.add(new Item(o,t));}}}
 public int getCount(){return items.size();}public RemoteViews getViewAt(int p){if(p<0||p>=items.size())return null;Item t=items.get(p);boolean done=StateStore.done(t.status);RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.todo_widget_row);v.setTextViewText(R.id.row_check,done?"☑":"☐");v.setTextColor(R.id.row_check,accent);v.setTextViewText(R.id.row_title,t.title);v.setTextViewText(R.id.row_client,t.client);v.setTextColor(R.id.row_title,done?(dark?0xffaaa1b5:0xff9b93a5):(dark?0xfff3eff8:0xff302b39));v.setTextColor(R.id.row_client,dark?0xffb8b0c5:0xff827b8b);v.setInt(R.id.row_title,"setPaintFlags",Paint.ANTI_ALIAS_FLAG|(done?Paint.STRIKE_THRU_TEXT_FLAG:0));Intent i=new Intent();i.putExtra("order",t.order);i.putExtra("task",t.id);v.setOnClickFillInIntent(R.id.row_root,i);return v;}public RemoteViews getLoadingView(){return null;}public int getViewTypeCount(){return 1;}public long getItemId(int p){return items.get(p).id.hashCode();}public boolean hasStableIds(){return true;}
 }
}
