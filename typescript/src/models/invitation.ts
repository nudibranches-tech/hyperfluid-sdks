// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

export interface Invitation {
  email: string;
  /** Seconds since the epoch. */
  expiresAt?: number | null | undefined;
  id: string;
  roles: string[];
  status: string;
}

/** Converts `Invitation` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationSerializer = {
  parse(json: any, path = "$"): Invitation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "expires_at", "id", "roles", "status"]),
      email: decodeString(json["email"], path, "email"),
      expiresAt:
        json["expires_at"] != null
          ? decodeInteger(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      id: decodeString(json["id"], path, "id"),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: Invitation): any {
    return {
      ...extraProperties(value, ["email", "expiresAt", "id", "roles", "status"]),
      email: value.email,
      expires_at: value.expiresAt,
      id: value.id,
      roles: value.roles,
      status: value.status,
    };
  },
};
