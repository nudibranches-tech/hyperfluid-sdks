// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface InvitationCreate {
  email: string;
  roles?: string[] | undefined;
}

/** Converts `InvitationCreate` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationCreateSerializer = {
  parse(json: any, path = "$"): InvitationCreate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "roles"]),
      email: decodeString(json["email"], path, "email"),
      roles:
        json["roles"] != null
          ? decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: InvitationCreate): any {
    return {
      ...extraProperties(value, ["email", "roles"]),
      email: value.email,
      roles: value.roles,
    };
  },
};
