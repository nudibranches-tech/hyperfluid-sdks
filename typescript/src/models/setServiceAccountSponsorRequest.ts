// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SetServiceAccountSponsorRequest {
  /** `users.id` of the new sponsor. */
  userId: string;
}

/** Converts `SetServiceAccountSponsorRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetServiceAccountSponsorRequestSerializer = {
  parse(json: any, path = "$"): SetServiceAccountSponsorRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["user_id"]),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: SetServiceAccountSponsorRequest): any {
    return {
      ...extraProperties(value, ["userId"]),
      user_id: value.userId,
    };
  },
};
