package com.kanishk.waterwidget;
final class Counter {
 private Counter() {}
 static int adjust(int current,int delta,int goal){return Math.max(0,Math.min(goal,current+delta));}
}
