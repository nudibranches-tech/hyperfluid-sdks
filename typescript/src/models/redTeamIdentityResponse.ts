// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RedTeamSeverity, RedTeamSeveritySerializer } from "./redTeamSeverity.js";
import {
  type RedTeamTriageState,
  RedTeamTriageStateSerializer,
} from "./redTeamTriageState.js";
import { type Verdict, VerdictSerializer } from "./verdict.js";

export interface RedTeamIdentityResponse {
  /**
   * The latest complete, unscoped tracked run of the repository did not
   * report this finding. Absence is never "fixed": only a member closes a
   * finding (D9).
   */
  absentFromLastCompleteRun: boolean;
  acceptedUntil?: Date | null | undefined;
  fingerprint: string;
  firstSeenRunId: string;
  id: string;
  lastOverallSeverity?: (RedTeamSeverity | (string & {})) | null | undefined;
  lastSeenRunId: string;
  lastVerdict: Verdict | (string & {});
  ownerValidatedAt?: Date | null | undefined;
  /**
   * A member validated this `needs_validation` lead by following its
   * plan. The verdict the audit produced is unchanged.
   */
  ownerValidatedBy?: string | null | undefined;
  repositoryId: string;
  title: string;
  triageAt?: Date | null | undefined;
  triageBy?: string | null | undefined;
  /**
   * The reason of the last triage change, as the member wrote it
   * (scrubbed). The full trail is `GET /findings/{identity_id}/events`.
   */
  triageReason?: string | null | undefined;
  triageState?: (RedTeamTriageState | (string & {})) | null | undefined;
}

/** Converts `RedTeamIdentityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamIdentityResponseSerializer = {
  parse(json: any, path = "$"): RedTeamIdentityResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "absent_from_last_complete_run",
        "accepted_until",
        "fingerprint",
        "first_seen_run_id",
        "id",
        "last_overall_severity",
        "last_seen_run_id",
        "last_verdict",
        "owner_validated_at",
        "owner_validated_by",
        "repository_id",
        "title",
        "triage_at",
        "triage_by",
        "triage_reason",
        "triage_state",
      ]),
      absentFromLastCompleteRun: decodeBoolean(
        json["absent_from_last_complete_run"],
        path,
        "absent_from_last_complete_run"
      ),
      acceptedUntil:
        json["accepted_until"] != null
          ? decodeDateTime(json["accepted_until"], path, "accepted_until")
          : json["accepted_until"],
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      firstSeenRunId: decodeString(json["first_seen_run_id"], path, "first_seen_run_id"),
      id: decodeString(json["id"], path, "id"),
      lastOverallSeverity:
        json["last_overall_severity"] != null
          ? RedTeamSeveritySerializer.parse(
              json["last_overall_severity"],
              decodePath(path, "last_overall_severity")
            )
          : json["last_overall_severity"],
      lastSeenRunId: decodeString(json["last_seen_run_id"], path, "last_seen_run_id"),
      lastVerdict: VerdictSerializer.parse(
        json["last_verdict"],
        decodePath(path, "last_verdict")
      ),
      ownerValidatedAt:
        json["owner_validated_at"] != null
          ? decodeDateTime(json["owner_validated_at"], path, "owner_validated_at")
          : json["owner_validated_at"],
      ownerValidatedBy:
        json["owner_validated_by"] != null
          ? decodeString(json["owner_validated_by"], path, "owner_validated_by")
          : json["owner_validated_by"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      title: decodeString(json["title"], path, "title"),
      triageAt:
        json["triage_at"] != null
          ? decodeDateTime(json["triage_at"], path, "triage_at")
          : json["triage_at"],
      triageBy:
        json["triage_by"] != null
          ? decodeString(json["triage_by"], path, "triage_by")
          : json["triage_by"],
      triageReason:
        json["triage_reason"] != null
          ? decodeString(json["triage_reason"], path, "triage_reason")
          : json["triage_reason"],
      triageState:
        json["triage_state"] != null
          ? RedTeamTriageStateSerializer.parse(
              json["triage_state"],
              decodePath(path, "triage_state")
            )
          : json["triage_state"],
    };
  },

  serialize(value: RedTeamIdentityResponse): any {
    return {
      ...extraProperties(value, [
        "absentFromLastCompleteRun",
        "acceptedUntil",
        "fingerprint",
        "firstSeenRunId",
        "id",
        "lastOverallSeverity",
        "lastSeenRunId",
        "lastVerdict",
        "ownerValidatedAt",
        "ownerValidatedBy",
        "repositoryId",
        "title",
        "triageAt",
        "triageBy",
        "triageReason",
        "triageState",
      ]),
      absent_from_last_complete_run: value.absentFromLastCompleteRun,
      accepted_until: value.acceptedUntil,
      fingerprint: value.fingerprint,
      first_seen_run_id: value.firstSeenRunId,
      id: value.id,
      last_overall_severity:
        value.lastOverallSeverity != null
          ? RedTeamSeveritySerializer.serialize(value.lastOverallSeverity)
          : value.lastOverallSeverity,
      last_seen_run_id: value.lastSeenRunId,
      last_verdict: VerdictSerializer.serialize(value.lastVerdict),
      owner_validated_at: value.ownerValidatedAt,
      owner_validated_by: value.ownerValidatedBy,
      repository_id: value.repositoryId,
      title: value.title,
      triage_at: value.triageAt,
      triage_by: value.triageBy,
      triage_reason: value.triageReason,
      triage_state:
        value.triageState != null
          ? RedTeamTriageStateSerializer.serialize(value.triageState)
          : value.triageState,
    };
  },
};
