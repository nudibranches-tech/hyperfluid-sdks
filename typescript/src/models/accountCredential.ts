// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface AccountCredential {
  createdAt?: Date | null | undefined;
  /** Id of the credential, the argument of the `delete_credential` account action. */
  id: string;
  label?: string | null | undefined;
}

/** Converts `AccountCredential` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountCredentialSerializer = {
  parse(json: any, path = "$"): AccountCredential {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["created_at", "id", "label"]),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      id: decodeString(json["id"], path, "id"),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
    };
  },

  serialize(value: AccountCredential): any {
    return {
      ...extraProperties(value, ["createdAt", "id", "label"]),
      created_at: value.createdAt,
      id: value.id,
      label: value.label,
    };
  },
};
