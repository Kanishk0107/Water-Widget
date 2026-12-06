package com.kanishk.waterwidget;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class CounterTest {
 @Test public void plusAndMinusUpdateCount(){assertEquals(7,Counter.adjust(6,1,10));assertEquals(5,Counter.adjust(6,-1,10));}
 @Test public void countCannotGoBelowZeroOrAboveGoal(){assertEquals(0,Counter.adjust(0,-1,10));assertEquals(10,Counter.adjust(10,1,10));}
 @Test public void customGoalIsRespected(){assertEquals(3,Counter.adjust(3,1,3));assertEquals(2,Counter.adjust(3,-1,3));}
}
