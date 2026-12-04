package org.EA5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class EventBasedTimerTests {

  @Test
  void alleListenerBekommenTicksBisZumStop() throws Exception {
    EventBasedTimer timer = new EventBasedTimer();
    CountDownLatch ersterTick = new CountDownLatch(2);
    AtomicInteger ticks = new AtomicInteger();
    timer.addTickListener(ersterTick::countDown);
    timer.addTickListener(
        () -> {
          ticks.incrementAndGet();
          ersterTick.countDown();
        });

    timer.start();
    try {
      // Erster Tick nach ca. 1 Sekunde, an beide Listener.
      assertTrue(ersterTick.await(3, TimeUnit.SECONDS), "kein Tick innerhalb von 3 s");
    } finally {
      timer.stop();
    }

    Thread.sleep(100); // ein evtl. gerade laufender Tick darf noch fertig werden
    int nachStop = ticks.get();
    Thread.sleep(1500);
    assertEquals(nachStop, ticks.get(), "nach stop() darf kein Tick mehr kommen");
  }
}
