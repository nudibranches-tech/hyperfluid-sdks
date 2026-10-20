// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface RevokedS3Key {
  /**
   * Keys the published floor cuts along with this one -- every key for the
   * same principal at a lower epoch. The floor is a minimum, so it cannot
   * spare them, and reporting them is the only way the caller learns.
   */
  alsoRevoked: string[];
  effectiveWithinSeconds: number;
  id: string;
  revokedAt: Date;
}

/** Converts `RevokedS3Key` values from (`parse`) and to (`serialize`) their JSON form. */
export const RevokedS3KeySerializer = {
  parse(json: any, path = "$"): RevokedS3Key {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "also_revoked",
        "effective_within_seconds",
        "id",
        "revoked_at",
      ]),
      alsoRevoked: decodeList(
        json["also_revoked"],
        path,
        "also_revoked",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      effectiveWithinSeconds: decodeInteger(
        json["effective_within_seconds"],
        path,
        "effective_within_seconds"
      ),
      id: decodeString(json["id"], path, "id"),
      revokedAt: decodeDateTime(json["revoked_at"], path, "revoked_at"),
    };
  },

  serialize(value: RevokedS3Key): any {
    return {
      ...extraProperties(value, [
        "alsoRevoked",
        "effectiveWithinSeconds",
        "id",
        "revokedAt",
      ]),
      also_revoked: value.alsoRevoked,
      effective_within_seconds: value.effectiveWithinSeconds,
      id: value.id,
      revoked_at: value.revokedAt,
    };
  },
};
