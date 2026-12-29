// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An entry of the organization's egress list expires soon; the list's
 * managers were told.
 */
export interface EgressEntryExpiringLog {
  /** Display form of the entry (`example.com:443/TCP`, or the platform rule's name). */
  destination: string;
  /** `platform-rule:<name>` for a reference, else the item key of the rule. */
  entryKey: string;
  /** RFC 3339. */
  expiresAt: string;
}

/** Converts `EgressEntryExpiringLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressEntryExpiringLogSerializer = {
  parse(json: any, path = "$"): EgressEntryExpiringLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "entry_key", "expires_at"]),
      destination: decodeString(json["destination"], path, "destination"),
      entryKey: decodeString(json["entry_key"], path, "entry_key"),
      expiresAt: decodeString(json["expires_at"], path, "expires_at"),
    };
  },

  serialize(value: EgressEntryExpiringLog): any {
    return {
      ...extraProperties(value, ["destination", "entryKey", "expiresAt"]),
      destination: value.destination,
      entry_key: value.entryKey,
      expires_at: value.expiresAt,
    };
  },
};
