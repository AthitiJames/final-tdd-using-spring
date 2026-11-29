package com.bank.service.internal;

import static org.junit.Assert.assertEquals;

import org.junit.Ignore;
import org.junit.Test;

import java.util.Random;

public class CaptchaRandomServiceTest {

  class MockRandom extends Random {
    public Integer count;

    @Override
    public int nextInt(int bound) {
      count++;
      return 50;
    }

  }

  @Test
  @Ignore
  public void testGenerateRandom() {
    // given
    MockRandom mockRandom = new MockRandom();
    CaptchaRandomService service = new CaptchaRandomService(mockRandom);

    // when
    Number result = service.generateRandom();

    System.out.println(result);
    // then
    assertEquals(2, mockRandom.count.intValue());
  }
}