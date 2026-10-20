// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface AtlasVerification {
  reviewedAt: string;
  runtimeVerified: boolean;
  status: string;
}

/** Converts `AtlasVerification` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasVerificationSerializer = {
  parse(json: any, path = "$"): AtlasVerification {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reviewed_at", "runtime_verified", "status"]),
      reviewedAt: decodeString(json["reviewed_at"], path, "reviewed_at"),
      runtimeVerified: decodeBoolean(json["runtime_verified"], path, "runtime_verified"),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: AtlasVerification): any {
    return {
      ...extraProperties(value, ["reviewedAt", "runtimeVerified", "status"]),
      reviewed_at: value.reviewedAt,
      runtime_verified: value.runtimeVerified,
      status: value.status,
    };
  },
};
