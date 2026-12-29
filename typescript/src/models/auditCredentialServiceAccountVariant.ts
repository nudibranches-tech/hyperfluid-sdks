// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The identity subject of the service account's token. */
export interface AuditCredentialServiceAccountVariant {
  subject: string;
  type: "service_account";
}

/** Converts `AuditCredentialServiceAccountVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditCredentialServiceAccountVariantSerializer = {
  parse(json: any, path = "$"): AuditCredentialServiceAccountVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["subject", "type"]),
      subject: decodeString(json["subject"], path, "subject"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "service_account")
          : "service_account",
    };
  },

  serialize(value: AuditCredentialServiceAccountVariant): any {
    return {
      ...extraProperties(value, ["subject", "type"]),
      subject: value.subject,
      type: value.type ?? "service_account",
    };
  },
};
