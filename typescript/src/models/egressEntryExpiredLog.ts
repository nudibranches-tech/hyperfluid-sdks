// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An entry of the organization's egress list expired: the console removed
 * it, and the items that relied on it are proposed again.
 */
export interface EgressEntryExpiredLog {
  /** Display form of the entry (`example.com:443/TCP`, or the platform rule's name). */
  destination: string;
  /** `platform-rule:<name>` for a reference, else the item key of the rule. */
  entryKey: string;
  /** RFC 3339. */
  expiredAt: string;
}

/** Converts `EgressEntryExpiredLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressEntryExpiredLogSerializer = {
  parse(json: any, path = "$"): EgressEntryExpiredLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "entry_key", "expired_at"]),
      destination: decodeString(json["destination"], path, "destination"),
      entryKey: decodeString(json["entry_key"], path, "entry_key"),
      expiredAt: decodeString(json["expired_at"], path, "expired_at"),
    };
  },

  serialize(value: EgressEntryExpiredLog): any {
    return {
      ...extraProperties(value, ["destination", "entryKey", "expiredAt"]),
      destination: value.destination,
      entry_key: value.entryKey,
      expired_at: value.expiredAt,
    };
  },
};
