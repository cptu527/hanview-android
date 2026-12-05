package com.moa.planner;
import android.content.*;import android.graphics.Color;import org.json.*;
final class StateStore {
 static final String PREF="moa_private";
 static synchronized String read(Context c){return c.getSharedPreferences(PREF,0).getString("state","");}
 static synchronized void write(Context c,String s){c.getSharedPreferences(PREF,0).edit().putString("state",s).commit();}
 static JSONObject state(Context c){try{return new JSONObject(read(c));}catch(Exception e){return new JSONObject();}}
 static boolean done(String s){return "완료".equals(s)||"전달완료".equals(s);}
 static int accent(JSONObject s){try{String a=s.optString("accent");if(!a.isEmpty())return Color.parseColor(a);switch(s.optString("theme")){case "pink":return Color.parseColor("#c76c91");case "mint":return Color.parseColor("#4b9582");case "cream":return Color.parseColor("#b68c55");case "sky":return Color.parseColor("#6193c9");case "dark":return Color.parseColor("#a894e4");default:return Color.parseColor("#8b76b9");}}catch(Exception e){return Color.parseColor("#8b76b9");}}
 static synchronized void toggle(Context c,String oid,String tid){try{JSONObject s=state(c);JSONArray os=s.optJSONArray("orders");if(os==null)return;for(int i=0;i<os.length();i++){JSONObject o=os.getJSONObject(i);if(!oid.equals(o.optString("id")))continue;JSONArray ts=o.optJSONArray("tasks");if(ts==null)return;for(int j=0;j<ts.length();j++){JSONObject t=ts.getJSONObject(j);if(tid.equals(t.optString("id"))){String old=t.optString("status");t.put("status",done(old)?"대기":"완료");write(c,s.toString());return;}}}}catch(Exception e){}}
}
