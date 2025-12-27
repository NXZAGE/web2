export function isRadiusValid(r) {
  if (typeof r !== "number" || isNaN(r)) {
    console.log(r);
    console.log("r is not a number. it's " + String(typeof(r)));
    console.log(`isnanr: ${isNaN(r)}`);
    return false;
  }
  if (r >= 1.0 && r <= 4.0) {
    return true;
  } else {
    console.log("r is not on bounds");
    return false;
  }
}
