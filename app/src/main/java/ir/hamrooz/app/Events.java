package ir.hamrooz.app;
import android.content.*;import android.icu.util.*;import org.json.*;import java.util.ArrayList;
final class Events {
 static final String[] MONTHS={"فروردین","اردیبهشت","خرداد","تیر","مرداد","شهریور","مهر","آبان","آذر","دی","بهمن","اسفند"};
 static String fa(Object x){String s=String.valueOf(x);for(int i=0;i<10;i++)s=s.replace((char)('0'+i),(char)('۰'+i));return s;}
 static Calendar day(int offset){Calendar c=new GregorianCalendar();c.set(Calendar.HOUR_OF_DAY,12);c.set(Calendar.MINUTE,0);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);c.add(Calendar.DATE,offset);return c;}
 static Calendar pers(Calendar c){Calendar p=Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));p.setTimeInMillis(c.getTimeInMillis());return p;}
 static String date(Calendar c){Calendar p=pers(c);return fa(p.get(Calendar.DATE))+" "+MONTHS[p.get(Calendar.MONTH)]+" "+fa(p.get(Calendar.YEAR));}
 static SharedPreferences prefs(Context c){return c.getSharedPreferences("hamrooz",0);}
 static JSONArray personal(Context c){try{return new JSONArray(prefs(c).getString("events","[]"));}catch(Exception e){return new JSONArray();}}
 static ArrayList<String> on(Context ctx,Calendar c){ArrayList<String> a=new ArrayList<>(); Calendar p=pers(c);IslamicCalendar h=new IslamicCalendar();h.setCalculationType(IslamicCalendar.CalculationType.ISLAMIC_CIVIL);h.setTimeInMillis(c.getTimeInMillis());h.add(Calendar.DATE,prefs(ctx).getInt("lunar",0));int m=c.get(Calendar.MONTH)+1,d=c.get(Calendar.DATE),pm=p.get(Calendar.MONTH)+1,pd=p.get(Calendar.DATE),hm=h.get(Calendar.MONTH)+1,hd=h.get(Calendar.DATE);
 if(m==2&&d==14)a.add("ولنتاین");if(m==3&&d==8)a.add("روز جهانی زن");if(pm==12&&pd==5)a.add("سپندارمذگان • جشن عشق ایرانی");if(hm==6&&hd==20)a.add("روز زن و مادر در ایران • ولادت حضرت فاطمه (س)");if(hm==7&&hd==13)a.add("روز مرد و پدر • ولادت امام علی (ع)");if(hm==12&&hd==1)a.add("سالروز ازدواج حضرت علی و فاطمه (س)");JSONArray j=personal(ctx);for(int i=0;i<j.length();i++){JSONObject o=j.optJSONObject(i);if(o!=null&&o.optInt("m")==pm&&Math.min(o.optInt("d"),p.getActualMaximum(Calendar.DATE))==pd)a.add(o.optString("name"));}return a;}
 static String month(Context ctx){StringBuilder s=new StringBuilder();int month=pers(day(0)).get(Calendar.MONTH);for(int i=0;i<32;i++){Calendar c=day(i);if(pers(c).get(Calendar.MONTH)!=month)break;for(String e:on(ctx,c))s.append(date(c)).append(" — ").append(e).append("\n");}return s.length()==0?"این ماه مناسبتی ثبت نشده است.":s.toString().trim();}
}