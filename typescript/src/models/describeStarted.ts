// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The describe Change opened. */
export interface DescribeStarted {
  changeId: string;
  number: number;
}

/** Converts `DescribeStarted` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeStartedSerializer = {
  parse(json: any, path = "$"): DescribeStarted {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_id", "number"]),
      changeId: decodeString(json["change_id"], path, "change_id"),
      number: decodeInteger(json["number"], path, "number"),
    };
  },

  serialize(value: DescribeStarted): any {
    return {
      ...extraProperties(value, ["changeId", "number"]),
      change_id: value.changeId,
      number: value.number,
    };
  },
};
