// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * What a member wrote about a change. It is untrusted text: a client shows it
 * as text, never as markup, a link or an instruction, and it reaches neither
 * an email nor the audit log.
 */
export interface DirectChangeText {
  acknowledgementNote?: string | null | undefined;
  /** The reason the member gave when they made the change. */
  reason?: string | null | undefined;
}

/** Converts `DirectChangeText` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectChangeTextSerializer = {
  parse(json: any, path = "$"): DirectChangeText {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["acknowledgement_note", "reason"]),
      acknowledgementNote:
        json["acknowledgement_note"] != null
          ? decodeString(json["acknowledgement_note"], path, "acknowledgement_note")
          : json["acknowledgement_note"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
    };
  },

  serialize(value: DirectChangeText): any {
    return {
      ...extraProperties(value, ["acknowledgementNote", "reason"]),
      acknowledgement_note: value.acknowledgementNote,
      reason: value.reason,
    };
  },
};
