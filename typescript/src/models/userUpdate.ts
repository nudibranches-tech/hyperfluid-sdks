// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface UserUpdate {
  enabled?: boolean | null | undefined;
}

/** Converts `UserUpdate` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserUpdateSerializer = {
  parse(json: any, path = "$"): UserUpdate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled"]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
    };
  },

  serialize(value: UserUpdate): any {
    return {
      ...extraProperties(value, ["enabled"]),
      enabled: value.enabled,
    };
  },
};
