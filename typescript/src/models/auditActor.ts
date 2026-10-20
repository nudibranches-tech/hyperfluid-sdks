// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The person behind a decision, when its `oauth_id` resolved to a console user. */
export interface AuditActor {
  email: string;
  firstName: string;
  id: string;
  lastName: string;
}

/** Converts `AuditActor` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditActorSerializer = {
  parse(json: any, path = "$"): AuditActor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "first_name", "id", "last_name"]),
      email: decodeString(json["email"], path, "email"),
      firstName: decodeString(json["first_name"], path, "first_name"),
      id: decodeString(json["id"], path, "id"),
      lastName: decodeString(json["last_name"], path, "last_name"),
    };
  },

  serialize(value: AuditActor): any {
    return {
      ...extraProperties(value, ["email", "firstName", "id", "lastName"]),
      email: value.email,
      first_name: value.firstName,
      id: value.id,
      last_name: value.lastName,
    };
  },
};
