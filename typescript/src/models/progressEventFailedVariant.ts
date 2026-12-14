// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * The step under way failed: the status and the body the same request would have been
 * refused with, so that the page says it in the same words.
 */
export interface ProgressEventFailedVariant {
  problem: { [key: string]: unknown };
  status: number;
  type: "failed";
}

/** Converts `ProgressEventFailedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventFailedVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventFailedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["problem", "status", "type"]),
      problem: decodeMap(json["problem"], path, "problem", (entry: any) => entry),
      status: decodeInteger(json["status"], path, "status"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "failed")
          : "failed",
    };
  },

  serialize(value: ProgressEventFailedVariant): any {
    return {
      ...extraProperties(value, ["problem", "status", "type"]),
      problem: value.problem,
      status: value.status,
      type: value.type ?? "failed",
    };
  },
};
