// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface MemberAdd {
  roles?: string[] | undefined;
  userId: string;
}

/** Converts `MemberAdd` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberAddSerializer = {
  parse(json: any, path = "$"): MemberAdd {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["roles", "user_id"]),
      roles:
        json["roles"] != null
          ? decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: MemberAdd): any {
    return {
      ...extraProperties(value, ["roles", "userId"]),
      roles: value.roles,
      user_id: value.userId,
    };
  },
};
