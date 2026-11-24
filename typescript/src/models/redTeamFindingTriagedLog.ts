// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a member's triage of a Red Team finding (ADR-0066 S6).
 * Ids, states and the acceptance date only: never the finding's text, and
 * never the member's reason (the module's triage trail holds it).
 */
export interface RedTeamFindingTriagedLog {
  acceptedUntil?: Date | null | undefined;
  /** `open`, `accepted_risk`, `fixed` or `false_positive`. */
  fromState: string;
  harborId: string;
  /** The finding identity (`red_team_finding_identities.id`). */
  identityId: string;
  /** Present on an owner validation: `true` recorded, `false` withdrawn. */
  ownerValidated?: boolean | null | undefined;
  repositoryId: string;
  toState: string;
}

/** Converts `RedTeamFindingTriagedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingTriagedLogSerializer = {
  parse(json: any, path = "$"): RedTeamFindingTriagedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepted_until",
        "from_state",
        "harbor_id",
        "identity_id",
        "owner_validated",
        "repository_id",
        "to_state",
      ]),
      acceptedUntil:
        json["accepted_until"] != null
          ? decodeDateTime(json["accepted_until"], path, "accepted_until")
          : json["accepted_until"],
      fromState: decodeString(json["from_state"], path, "from_state"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      identityId: decodeString(json["identity_id"], path, "identity_id"),
      ownerValidated:
        json["owner_validated"] != null
          ? decodeBoolean(json["owner_validated"], path, "owner_validated")
          : json["owner_validated"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      toState: decodeString(json["to_state"], path, "to_state"),
    };
  },

  serialize(value: RedTeamFindingTriagedLog): any {
    return {
      ...extraProperties(value, [
        "acceptedUntil",
        "fromState",
        "harborId",
        "identityId",
        "ownerValidated",
        "repositoryId",
        "toState",
      ]),
      accepted_until: value.acceptedUntil,
      from_state: value.fromState,
      harbor_id: value.harborId,
      identity_id: value.identityId,
      owner_validated: value.ownerValidated,
      repository_id: value.repositoryId,
      to_state: value.toState,
    };
  },
};
