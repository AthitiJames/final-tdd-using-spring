package com.bank.service.internal;

import java.util.Random;

public class CaptchaRandomService {

  private final Random random;

  public CaptchaRandomService(Random random) {
    this.random = random;
  }

  public Number generateRandom() {
    return random.nextInt(100) + 1;
  }

}
