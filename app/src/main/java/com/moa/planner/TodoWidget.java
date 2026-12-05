package com.moa.planner;
import android.app.*;import android.appwidget.*;import android.content.*;import android.net.Uri;import android.os.Build;import android.widget.RemoteViews;import android.graphics.Color;import org.json.*;
public class TodoWidget extends AppWidgetProvider {
 static final String TOGGLE="com.moa.planner.TOGGLE_TASK";
 @Override public void onReceive(Context c,Intent i){super.onReceive(c,i);if(TOGGLE.equals(i.getAction())){String o=i.getStringExtra("order"),t=i.getStringExtra("task");if(o!=null&&t!=null){StateStore.toggle(c,o,t);refresh(c);}}}
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids)update(c,m,id);}
 static void refresh(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);for(int id:m.getAppWidgetIds(new ComponentName(c,TodoWidget.class))){update(c,m,id);m.notifyAppWidgetViewDataChanged(id,R.id.widget_list);}}
 static void update(Context c,AppWidgetManager m,int id){JSONObject s=StateStore.state(c);boolean dark="dark".equals(s.optString("theme"));int total=0,left=0;JSONArray os=s.optJSONArray("orders");if(os!=null)for(int i=0;i<os.length();i++){JSONObject o=os.optJSONObject(i);JSONArray ts=o==null?null:o.optJSONArray("tasks");if(ts!=null)for(int j=0;j<ts.length();j++){JSONObject t=ts.optJSONObject(j);if(t!=null){total++;if(!StateStore.done(t.optString("status")))left++;}}}
 RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.todo_widget);v.setTextColor(R.id.widget_title,StateStore.accent(s));v.setTextColor(R.id.widget_count,dark?0xffd4cce0:0xff827b8b);v.setTextColor(R.id.widget_empty,dark?0xffd4cce0:0xff827b8b);v.setInt(R.id.widget_root,"setBackgroundColor",dark?0xff2e2c36:Color.WHITE);v.setTextViewText(R.id.widget_count,"남은 "+left+" / "+total);
 Intent svc=new Intent(c,TodoWidgetService.class);svc.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);svc.setData(Uri.parse("moa://widget/"+id));v.setRemoteAdapter(R.id.widget_list,svc);v.setEmptyView(R.id.widget_list,R.id.widget_empty);
 Intent open=new Intent(c,MainActivity.class);open.putExtra("widget_open",true);v.setOnClickPendingIntent(R.id.widget_header,PendingIntent.getActivity(c,id,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
 Intent toggle=new Intent(c,TodoWidget.class).setAction(TOGGLE);toggle.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);int flags=PendingIntent.FLAG_UPDATE_CURRENT;if(Build.VERSION.SDK_INT>=31)flags|=PendingIntent.FLAG_MUTABLE;v.setPendingIntentTemplate(R.id.widget_list,PendingIntent.getBroadcast(c,id,toggle,flags));m.updateAppWidget(id,v);}
}
