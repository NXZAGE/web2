import { drawVisualization } from "./canvas.js";
import { updateHitLog } from "./hit_log.js";

window.onload = () => {
  updateHitLog();
  const curR = $("#rInput").val();
  drawVisualization(Number(curR)); // TODO MAKE R SUPPORT
}