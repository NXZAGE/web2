export let HITLOG = [];
const TABLE_PROPS = {
  cols: 4,
  table_class: "log-table",
  table_id: "log-table",
  tr_class: "log-tr",
  td_class: "log-td"
};

export function logOf(x, y, r, hit, exec_time, timestamp) {
  return {
    x: x,
    y: y,
    r: r,
    hit: hit,
    execTime: exec_time,
    timestamp: timestamp
  };
}

export function putLog(log) {
  HITLOG.push(log);
  const $table = $("#log-table");
  const $log = $("<tr>").addClass(TABLE_PROPS.tr_class);
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(log.x.toFixed(3)));
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(log.y.toFixed(3)));
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(log.r.toFixed(3)));
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(log.hit));
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(`${log.execTime} ns`));
  $log.append($("<td>").addClass(TABLE_PROPS.td_class).text(log.timestamp));
  $table.append($log);
}

export function updateHitLog() {
  HITLOG = PARSED_HIT_LOG;
  HITLOG.forEach((log) => putLog(log));
}