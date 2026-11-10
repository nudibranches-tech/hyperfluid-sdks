// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject } from "../decode.js";

export interface AccountPassword {
  /** When the current password was set. */
  updatedAt?: Date | null | undefined;
}

/** Converts `AccountPassword` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountPasswordSerializer = {
  parse(json: any, path = "$"): AccountPassword {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["updated_at"]),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: AccountPassword): any {
    return {
      ...extraProperties(value, ["updatedAt"]),
      updated_at: value.updatedAt,
    };
  },
};
