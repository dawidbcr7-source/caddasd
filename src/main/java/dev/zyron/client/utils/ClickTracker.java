package dev.zyron.client.utils;
import java.util.ArrayDeque;
import java.util.Deque;
public final class ClickTracker {
 private final Deque<Long> clicks=new ArrayDeque<>();
 private final Deque<Long> intervals=new ArrayDeque<>();
 private long last=0; private boolean down=false; private long total=0;
 public void update(boolean isDown){
 long now=System.currentTimeMillis();
 if(isDown&&!down){clicks.addLast(now);total++;if(last>0){intervals.addLast(now-last);while(intervals.size()>50)intervals.removeFirst();}last=now;}
 down=isDown;
 while(!clicks.isEmpty()&&now-clicks.peekFirst()>1000)clicks.removeFirst();
 }
 public int cps(){return clicks.size();}
 public long total(){return total;}
 public double avgInterval(){if(intervals.isEmpty())return 0;long s=0;for(long l:intervals)s+=l;return s/(double)intervals.size();}
 public long minInterval(){long m=Long.MAX_VALUE;for(long l:intervals)m=Math.min(m,l);return intervals.isEmpty()?0:m;}
 public long maxInterval(){long m=0;for(long l:intervals)m=Math.max(m,l);return m;}
 public double stdDev(){if(intervals.size()<2)return 0;double a=avgInterval(),s=0;for(long l:intervals)s+=(l-a)*(l-a);return Math.sqrt(s/intervals.size());}
 public void reset(){clicks.clear();intervals.clear();last=0;total=0;}
}
