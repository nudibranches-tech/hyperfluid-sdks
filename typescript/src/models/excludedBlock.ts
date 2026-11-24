// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ExcludedBlock {
  block: string;
  reason: string;
}

/** Converts `ExcludedBlock` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExcludedBlockSerializer = {
  parse(json: any, path = "$"): ExcludedBlock {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["block", "reason"]),
      block: decodeString(json["block"], path, "block"),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: ExcludedBlock): any {
    return {
      ...extraProperties(value, ["block", "reason"]),
      block: value.block,
      reason: value.reason,
    };
  },
};
