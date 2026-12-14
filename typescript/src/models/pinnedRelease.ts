// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The release an environment runs: what it is, who put it there and when. */
export interface PinnedRelease {
  /** Absent when the pin did not record the time. */
  at?: Date | null | undefined;
  /** Absent when the pin did not record the person. */
  by?: string | null | undefined;
  id: string;
  number?: number | null | undefined;
  patch: number;
}

/** Converts `PinnedRelease` values from (`parse`) and to (`serialize`) their JSON form. */
export const PinnedReleaseSerializer = {
  parse(json: any, path = "$"): PinnedRelease {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "id", "number", "patch"]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      id: decodeString(json["id"], path, "id"),
      number:
        json["number"] != null
          ? decodeInteger(json["number"], path, "number")
          : json["number"],
      patch: decodeInteger(json["patch"], path, "patch"),
    };
  },

  serialize(value: PinnedRelease): any {
    return {
      ...extraProperties(value, ["at", "by", "id", "number", "patch"]),
      at: value.at,
      by: value.by,
      id: value.id,
      number: value.number,
      patch: value.patch,
    };
  },
};
