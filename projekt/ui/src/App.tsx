import { useEffect, useRef, useState } from 'react';
import { loadBridge } from './bridge/gameBridge.ts';
import { parseState } from './bridge/state.ts';
import { createGameLoop, type GameLoop } from './game/GameLoop.ts';
import { createKeyboard, type Keyboard } from './game/keyboard.ts';
import { drawBoard, SCALE } from './render/drawBoard.ts';
import { drawPlayer } from './render/drawPlayer.ts';

function App() {
  const canvasRef = useRef<HTMLCanvasElement>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    let active = true;
    let keyboard: Keyboard | null = null;
    let loop: GameLoop | null = null;

    loadBridge()
      .then((bridge) => {
        const canvas = canvasRef.current;
        if (!active || canvas === null) {
          return;
        }
        bridge.startNewGame();
        const firstState = parseState(bridge.getState());
        if (firstState === null) {
          return;
        }
        canvas.width = firstState.width * firstState.cellSize * SCALE;
        canvas.height = firstState.height * firstState.cellSize * SCALE;
        const ctx = canvas.getContext('2d');
        if (ctx === null) {
          setError('Canvas 2D is not available');
          return;
        }

        const draw = () => {
          const state = parseState(bridge.getState());
          if (state === null) {
            return;
          }
          drawBoard(ctx, state);
          drawPlayer(ctx, state);
        };

        keyboard = createKeyboard();
        loop = createGameLoop(bridge, keyboard, draw);
      })
      .catch((err: unknown) => {
        console.error('WASM Load Error:', err);
        if (active) {
          setError(String(err));
        }
      });

    return () => {
      active = false;
      loop?.stop();
      keyboard?.dispose();
    };
  }, []);

  return (
    <div style={{ marginTop: '24px', fontFamily: 'sans-serif' }}>
      <h1>Bomberman</h1>
      {error !== null && <h2 style={{ color: 'red' }}>Błąd: {error}</h2>}
      <canvas ref={canvasRef} style={{ maxWidth: '100%', imageRendering: 'pixelated' }} />
    </div>
  );
}

export default App;
