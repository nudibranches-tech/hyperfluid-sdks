// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PersonRole, PersonRoleSerializer } from "./personRole.js";
/** A person of a product with every role they hold on it. */
export interface ProductPerson {
  /** As the group lists it. */
  email?: string | null | undefined;
  roles: (PersonRole | (string & {}))[];
  userId: string;
}

/** Converts `ProductPerson` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductPersonSerializer = {
  parse(json: any, path = "$"): ProductPerson {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "roles", "user_id"]),
      email:
        json["email"] != null
          ? decodeString(json["email"], path, "email")
          : json["email"],
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        PersonRoleSerializer.parse(item, decodePath(p, i))
      ),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: ProductPerson): any {
    return {
      ...extraProperties(value, ["email", "roles", "userId"]),
      email: value.email,
      roles: value.roles.map((item: any) => PersonRoleSerializer.serialize(item)),
      user_id: value.userId,
    };
  },
};
