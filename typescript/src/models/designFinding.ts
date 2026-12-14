// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type FindingBox, FindingBoxSerializer } from "./findingBox.js";
/** A finding of a check on one render, with the width it was found at. */
export interface DesignFinding {
  box?: FindingBox | null | undefined;
  check: string;
  message: string;
  rule?: string | null | undefined;
  selector?: string | null | undefined;
  width: number;
}

/** Converts `DesignFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignFindingSerializer = {
  parse(json: any, path = "$"): DesignFinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["box", "check", "message", "rule", "selector", "width"]),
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
      width: decodeInteger(json["width"], path, "width"),
    };
  },

  serialize(value: DesignFinding): any {
    return {
      ...extraProperties(value, ["box", "check", "message", "rule", "selector", "width"]),
      box: value.box != null ? FindingBoxSerializer.serialize(value.box) : value.box,
      check: value.check,
      message: value.message,
      rule: value.rule,
      selector: value.selector,
      width: value.width,
    };
  },
};
