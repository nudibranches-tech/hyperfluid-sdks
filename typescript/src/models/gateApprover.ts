// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** A person whose approval counts. */
export interface GateApprover {
  at: Date;
  name: string;
  userId: string;
}

/** Converts `GateApprover` values from (`parse`) and to (`serialize`) their JSON form. */
export const GateApproverSerializer = {
  parse(json: any, path = "$"): GateApprover {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "name", "user_id"]),
      at: decodeDateTime(json["at"], path, "at"),
      name: decodeString(json["name"], path, "name"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: GateApprover): any {
    return {
      ...extraProperties(value, ["at", "name", "userId"]),
      at: value.at,
      name: value.name,
      user_id: value.userId,
    };
  },
};
