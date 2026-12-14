// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Everything asked is done. */
export interface ProgressEventDoneVariant {
  type: "done";
}

/** Converts `ProgressEventDoneVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventDoneVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventDoneVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "done")
          : "done",
    };
  },

  serialize(value: ProgressEventDoneVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "done",
    };
  },
};
