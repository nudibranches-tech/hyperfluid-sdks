// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DenyCodeAccessAskRequest {
  /** Told to the agent. */
  note?: string | null | undefined;
}

/** Converts `DenyCodeAccessAskRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DenyCodeAccessAskRequestSerializer = {
  parse(json: any, path = "$"): DenyCodeAccessAskRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note"]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
    };
  },

  serialize(value: DenyCodeAccessAskRequest): any {
    return {
      ...extraProperties(value, ["note"]),
      note: value.note,
    };
  },
};
