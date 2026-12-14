// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FindingBox, FindingBoxSerializer } from "./findingBox.js";
/** One check's finding on one render (UX revision 9.5 "Checks"). */
export interface RenderFinding {
  box?: FindingBox | null | undefined;
  /** `contrast`, `keyboard`, `tokens`, `translations`, `vocabulary`. */
  check: string;
  message: string;
  rule?: string | null | undefined;
  selector?: string | null | undefined;
}

/** Converts `RenderFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const RenderFindingSerializer = {
  parse(json: any, path = "$"): RenderFinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["box", "check", "message", "rule", "selector"]),
      box:
        json["box"] != null
          ? FindingBoxSerializer.parse(json["box"], decodePath(path, "box"))
          : json["box"],
      check: decodeString(json["check"], path, "check"),
      message: decodeString(json["message"], path, "message"),
      rule:
        json["rule"] != null ? decodeString(json["rule"], path, "rule") : json["rule"],
      selector:
        json["selector"] != null
          ? decodeString(json["selector"], path, "selector")
          : json["selector"],
    };
  },

  serialize(value: RenderFinding): any {
    return {
      ...extraProperties(value, ["box", "check", "message", "rule", "selector"]),
      box: value.box != null ? FindingBoxSerializer.serialize(value.box) : value.box,
      check: value.check,
      message: value.message,
      rule: value.rule,
      selector: value.selector,
    };
  },
};
