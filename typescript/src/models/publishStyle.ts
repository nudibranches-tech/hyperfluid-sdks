// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PublishStyle {
  note?: string | null | undefined;
  revision: number;
}

/** Converts `PublishStyle` values from (`parse`) and to (`serialize`) their JSON form. */
export const PublishStyleSerializer = {
  parse(json: any, path = "$"): PublishStyle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note", "revision"]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      revision: decodeInteger(json["revision"], path, "revision"),
    };
  },

  serialize(value: PublishStyle): any {
    return {
      ...extraProperties(value, ["note", "revision"]),
      note: value.note,
      revision: value.revision,
    };
  },
};
