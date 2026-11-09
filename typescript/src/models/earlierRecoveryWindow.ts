// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject } from "../decode.js";
/**
 * What an archive a database wrote before its current one can restore, kept
 * until `expires_at` (ADR-0047 D8).
 */
export interface EarlierRecoveryWindow {
  end: Date;
  expiresAt: Date;
  start: Date;
}

/** Converts `EarlierRecoveryWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const EarlierRecoveryWindowSerializer = {
  parse(json: any, path = "$"): EarlierRecoveryWindow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end", "expires_at", "start"]),
      end: decodeDateTime(json["end"], path, "end"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      start: decodeDateTime(json["start"], path, "start"),
    };
  },

  serialize(value: EarlierRecoveryWindow): any {
    return {
      ...extraProperties(value, ["end", "expiresAt", "start"]),
      end: value.end,
      expires_at: value.expiresAt,
      start: value.start,
    };
  },
};
