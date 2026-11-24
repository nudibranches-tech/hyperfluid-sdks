// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * `PUT /findings/{identity_id}/owner-validation`: a member followed a
 * `needs_validation` lead's validation plan (`true`), or withdraws that
 * (`false`). The verdict and the triage state do not move.
 */
export interface RedTeamOwnerValidationRequest {
  reason?: string | null | undefined;
  validated: boolean;
}

/** Converts `RedTeamOwnerValidationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamOwnerValidationRequestSerializer = {
  parse(json: any, path = "$"): RedTeamOwnerValidationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "validated"]),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      validated: decodeBoolean(json["validated"], path, "validated"),
    };
  },

  serialize(value: RedTeamOwnerValidationRequest): any {
    return {
      ...extraProperties(value, ["reason", "validated"]),
      reason: value.reason,
      validated: value.validated,
    };
  },
};
