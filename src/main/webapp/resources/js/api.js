import { logOf, putLog } from './hit_log.js';
import { API } from './vars.js'

export async function checkHit(x, y, r) {
  const params = _assemblyQuerryParams(x, y, r);
  const response = await fetch(API, {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
      "Accept": "application/json"
    },
    body: params.assembled,
  });
  const data = await response.json();
  if (response.ok) {
    handleSuccess(x, y, r, data);
  } else {
    handleError(response.status, response.statusText, data);
  }
}

function handleSuccess(x, y, r, res) {
  const log = {
    params: `(x=${x}, y=${y}, r=${r})`,
    result: res.hit,
    exec_time: res.execTime,
    timestamp: res.timestamp,
  };
  // TODO какое-то оповещение на страничке
  putLog(logOf(x, y, r, res.hit, res.execTime, res.timestamp));
  alert(res.hit ? "Hit!" : "Miss.");
}

function handleError(status, statusText, details) {
  console.log(`Error ${status}: ${statusText}`);
  alert(`Failed: ${details.error_message}`);
}

function _assemblyQuerryParams(x, y, r) {
  // validate(x, y, r); 
  // TODO make validation
  const params = new URLSearchParams();
  params.append("x", x);
  params.append("y", y);
  params.append("r", r);
  return {
    assembled: params,
    x: x,
    y: y,
    r: r,
  };
}