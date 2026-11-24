// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamTriageState,
  RedTeamTriageStateSerializer,
} from "./redTeamTriageState.js";
/** `PUT /findings/{identity_id}/triage`. */
export interface RedTeamTriageRequest {
  /**
   * Required for `accepted_risk`, and only there: in the future, and at
   * most `redTeam.maxRiskAcceptanceDays` away. The finding returns to
   * `open` when it passes.
   */
  acceptedUntil?: Date | null | undefined;
  /**
   * Required for `accepted_risk` and `false_positive`; at most 2,000
   * characters. Stored scrubbed of credential shapes.
   */
  reason?: string | null | undefined;
  state: RedTeamTriageState;
}

/** Converts `RedTeamTriageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTriageRequestSerializer = {
  parse(json: any, path = "$"): RedTeamTriageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["accepted_until", "reason", "state"]),
      acceptedUntil:
        json["accepted_until"] != null
          ? decodeDateTime(json["accepted_until"], path, "accepted_until")
          : json["accepted_until"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      state: RedTeamTriageStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: RedTeamTriageRequest): any {
    return {
      ...extraProperties(value, ["acceptedUntil", "reason", "state"]),
      accepted_until: value.acceptedUntil,
      reason: value.reason,
      state: RedTeamTriageStateSerializer.serialize(value.state),
    };
  },
};
