// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamTriageActorKind,
  RedTeamTriageActorKindSerializer,
} from "./redTeamTriageActorKind.js";
import {
  type RedTeamTriageEventKind,
  RedTeamTriageEventKindSerializer,
} from "./redTeamTriageEventKind.js";
import {
  type RedTeamTriageState,
  RedTeamTriageStateSerializer,
} from "./redTeamTriageState.js";
import { type Verdict, VerdictSerializer } from "./verdict.js";
/** One event of an identity's triage trail. */
export interface RedTeamTriageEventResponse {
  acceptedUntil?: Date | null | undefined;
  /**
   * The member, for `user` and `service_account`; absent for a run or the
   * sweep.
   */
  actorId?: string | null | undefined;
  actorKind: RedTeamTriageActorKind | (string & {});
  createdAt: Date;
  fromState?: (RedTeamTriageState | (string & {})) | null | undefined;
  fromVerdict?: (Verdict | (string & {})) | null | undefined;
  id: string;
  identityId: string;
  kind: RedTeamTriageEventKind | (string & {});
  reason?: string | null | undefined;
  /** The run, for `reopen` and `verdict_change`. */
  runId?: string | null | undefined;
  toState: RedTeamTriageState | (string & {});
  toVerdict?: (Verdict | (string & {})) | null | undefined;
}

/** Converts `RedTeamTriageEventResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTriageEventResponseSerializer = {
  parse(json: any, path = "$"): RedTeamTriageEventResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepted_until",
        "actor_id",
        "actor_kind",
        "created_at",
        "from_state",
        "from_verdict",
        "id",
        "identity_id",
        "kind",
        "reason",
        "run_id",
        "to_state",
        "to_verdict",
      ]),
      acceptedUntil:
        json["accepted_until"] != null
          ? decodeDateTime(json["accepted_until"], path, "accepted_until")
          : json["accepted_until"],
      actorId:
        json["actor_id"] != null
          ? decodeString(json["actor_id"], path, "actor_id")
          : json["actor_id"],
      actorKind: RedTeamTriageActorKindSerializer.parse(
        json["actor_kind"],
        decodePath(path, "actor_kind")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      fromState:
        json["from_state"] != null
          ? RedTeamTriageStateSerializer.parse(
              json["from_state"],
              decodePath(path, "from_state")
            )
          : json["from_state"],
      fromVerdict:
        json["from_verdict"] != null
          ? VerdictSerializer.parse(
              json["from_verdict"],
              decodePath(path, "from_verdict")
            )
          : json["from_verdict"],
      id: decodeString(json["id"], path, "id"),
      identityId: decodeString(json["identity_id"], path, "identity_id"),
      kind: RedTeamTriageEventKindSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      runId:
        json["run_id"] != null
          ? decodeString(json["run_id"], path, "run_id")
          : json["run_id"],
      toState: RedTeamTriageStateSerializer.parse(
        json["to_state"],
        decodePath(path, "to_state")
      ),
      toVerdict:
        json["to_verdict"] != null
          ? VerdictSerializer.parse(json["to_verdict"], decodePath(path, "to_verdict"))
          : json["to_verdict"],
    };
  },

  serialize(value: RedTeamTriageEventResponse): any {
    return {
      ...extraProperties(value, [
        "acceptedUntil",
        "actorId",
        "actorKind",
        "createdAt",
        "fromState",
        "fromVerdict",
        "id",
        "identityId",
        "kind",
        "reason",
        "runId",
        "toState",
        "toVerdict",
      ]),
      accepted_until: value.acceptedUntil,
      actor_id: value.actorId,
      actor_kind: RedTeamTriageActorKindSerializer.serialize(value.actorKind),
      created_at: value.createdAt,
      from_state:
        value.fromState != null
          ? RedTeamTriageStateSerializer.serialize(value.fromState)
          : value.fromState,
      from_verdict:
        value.fromVerdict != null
          ? VerdictSerializer.serialize(value.fromVerdict)
          : value.fromVerdict,
      id: value.id,
      identity_id: value.identityId,
      kind: RedTeamTriageEventKindSerializer.serialize(value.kind),
      reason: value.reason,
      run_id: value.runId,
      to_state: RedTeamTriageStateSerializer.serialize(value.toState),
      to_verdict:
        value.toVerdict != null
          ? VerdictSerializer.serialize(value.toVerdict)
          : value.toVerdict,
    };
  },
};
