import type { GameBridge } from '../bridge/gameBridge.ts';
import type { Keyboard } from './keyboard.ts';

export const TICK_MS = 1000 / 60;
const MAX_FRAME_MS = 250;

export interface GameLoop {
  stop(): void;
}

export function createGameLoop(bridge: GameBridge, keyboard: Keyboard, draw: () => void): GameLoop {
  let running = true;
  let frameId = 0;
  let lastTime: number | null = null;
  let accumulator = 0;

  const frame = (now: number) => {
    if (!running) {
      return;
    }
    if (lastTime !== null) {
      accumulator += Math.min(now - lastTime, MAX_FRAME_MS);
    }
    lastTime = now;

    while (accumulator >= TICK_MS) {
      bridge.tick(keyboard.mask());
      accumulator -= TICK_MS;
    }

    draw();
    frameId = requestAnimationFrame(frame);
  };

  frameId = requestAnimationFrame(frame);

  return {
    stop: () => {
      running = false;
      cancelAnimationFrame(frameId);
    },
  };
}
