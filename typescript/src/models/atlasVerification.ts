// this file is @generated
import { extraProperties } from "../json.js";

export interface AtlasVerification {
  reviewedAt: string;
  runtimeVerified: boolean;
  status: string;
}

/** Converts `AtlasVerification` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasVerificationSerializer = {
  parse(json: any): AtlasVerification {
    return {
      ...extraProperties(json, ["reviewed_at", "runtime_verified", "status"]),
      reviewedAt: json["reviewed_at"],
      runtimeVerified: json["runtime_verified"],
      status: json["status"],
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
