// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** Who acknowledged a change, and when. */
export interface Acknowledgement {
  at: Date;
  by?: string | null | undefined;
  display: string;
}

/** Converts `Acknowledgement` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcknowledgementSerializer = {
  parse(json: any, path = "$"): Acknowledgement {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "display"]),
      at: decodeDateTime(json["at"], path, "at"),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      display: decodeString(json["display"], path, "display"),
    };
  },

  serialize(value: Acknowledgement): any {
    return {
      ...extraProperties(value, ["at", "by", "display"]),
      at: value.at,
      by: value.by,
      display: value.display,
    };
  },
};
