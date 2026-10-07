// this file is @generated
import { extraProperties } from "../json.js";
/** Count of denials for a user. */
export interface UserDenialCount {
  count: number;
  userId: string;
}

/** Converts `UserDenialCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserDenialCountSerializer = {
  parse(json: any): UserDenialCount {
    return {
      ...extraProperties(json, ["count", "user_id"]),
      count: json["count"],
      userId: json["user_id"],
    };
  },

  serialize(value: UserDenialCount): any {
    return {
      ...extraProperties(value, ["count", "userId"]),
      count: value.count,
      user_id: value.userId,
    };
  },
};
