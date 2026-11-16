// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ScmCredentialCheck,
  ScmCredentialCheckSerializer,
} from "./scmCredentialCheck.js";
import {
  type ScmCredentialSource,
  ScmCredentialSourceSerializer,
} from "./scmCredentialSource.js";
import {
  type ScmCredentialState,
  ScmCredentialStateSerializer,
} from "./scmCredentialState.js";
import { type ScmPodCheck, ScmPodCheckSerializer } from "./scmPodCheck.js";
import { type ScmSecretScope, ScmSecretScopeSerializer } from "./scmSecretScope.js";

export interface WorkstationScmCredentialHealth {
  /** The caller may rotate the token of this secret in place. */
  canRotateInPlace: boolean;
  /** When the oldest part of this answer was computed. */
  checkedAt: Date;
  credential?: ScmCredentialCheck | null | undefined;
  pod?: ScmPodCheck | null | undefined;
  /** `github` | `gitlab` | `forgejo`. */
  provider: string;
  /** The operator applied the last refresh request. */
  refreshObserved: boolean;
  refreshRequestedAt?: Date | null | undefined;
  /**
   * A category, never a message from the forge, when the last re-mint failed.
   * The workstation keeps the token it had.
   */
  remintError?: string | null | undefined;
  /**
   * The operator handled the last re-mint request (it may have failed: see
   * `remint_error`).
   */
  remintObserved: boolean;
  /** When the last re-mint of a minted token was requested. */
  remintRequestedAt?: Date | null | undefined;
  /** The operator recreated the pod for the last restart request. */
  restartObserved: boolean;
  /** When the last pod restart ("Restart to apply") was requested. */
  restartRequestedAt?: Date | null | undefined;
  scmSecretId?: string | null | undefined;
  /**
   * Workstations of the organization bound to the secret. A count only,
   * never names.
   */
  secretBoundWorkstations?: number | null | undefined;
  secretName?: string | null | undefined;
  secretScope?: (ScmSecretScope | (string & {})) | null | undefined;
  source: ScmCredentialSource | (string & {});
  state: ScmCredentialState | (string & {});
}

/** Converts `WorkstationScmCredentialHealth` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationScmCredentialHealthSerializer = {
  parse(json: any, path = "$"): WorkstationScmCredentialHealth {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_rotate_in_place",
        "checked_at",
        "credential",
        "pod",
        "provider",
        "refresh_observed",
        "refresh_requested_at",
        "remint_error",
        "remint_observed",
        "remint_requested_at",
        "restart_observed",
        "restart_requested_at",
        "scm_secret_id",
        "secret_bound_workstations",
        "secret_name",
        "secret_scope",
        "source",
        "state",
      ]),
      canRotateInPlace: decodeBoolean(
        json["can_rotate_in_place"],
        path,
        "can_rotate_in_place"
      ),
      checkedAt: decodeDateTime(json["checked_at"], path, "checked_at"),
      credential:
        json["credential"] != null
          ? ScmCredentialCheckSerializer.parse(
              json["credential"],
              decodePath(path, "credential")
            )
          : json["credential"],
      pod:
        json["pod"] != null
          ? ScmPodCheckSerializer.parse(json["pod"], decodePath(path, "pod"))
          : json["pod"],
      provider: decodeString(json["provider"], path, "provider"),
      refreshObserved: decodeBoolean(json["refresh_observed"], path, "refresh_observed"),
      refreshRequestedAt:
        json["refresh_requested_at"] != null
          ? decodeDateTime(json["refresh_requested_at"], path, "refresh_requested_at")
          : json["refresh_requested_at"],
      remintError:
        json["remint_error"] != null
          ? decodeString(json["remint_error"], path, "remint_error")
          : json["remint_error"],
      remintObserved: decodeBoolean(json["remint_observed"], path, "remint_observed"),
      remintRequestedAt:
        json["remint_requested_at"] != null
          ? decodeDateTime(json["remint_requested_at"], path, "remint_requested_at")
          : json["remint_requested_at"],
      restartObserved: decodeBoolean(json["restart_observed"], path, "restart_observed"),
      restartRequestedAt:
        json["restart_requested_at"] != null
          ? decodeDateTime(json["restart_requested_at"], path, "restart_requested_at")
          : json["restart_requested_at"],
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
      secretBoundWorkstations:
        json["secret_bound_workstations"] != null
          ? decodeInteger(
              json["secret_bound_workstations"],
              path,
              "secret_bound_workstations"
            )
          : json["secret_bound_workstations"],
      secretName:
        json["secret_name"] != null
          ? decodeString(json["secret_name"], path, "secret_name")
          : json["secret_name"],
      secretScope:
        json["secret_scope"] != null
          ? ScmSecretScopeSerializer.parse(
              json["secret_scope"],
              decodePath(path, "secret_scope")
            )
          : json["secret_scope"],
      source: ScmCredentialSourceSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      state: ScmCredentialStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: WorkstationScmCredentialHealth): any {
    return {
      ...extraProperties(value, [
        "canRotateInPlace",
        "checkedAt",
        "credential",
        "pod",
        "provider",
        "refreshObserved",
        "refreshRequestedAt",
        "remintError",
        "remintObserved",
        "remintRequestedAt",
        "restartObserved",
        "restartRequestedAt",
        "scmSecretId",
        "secretBoundWorkstations",
        "secretName",
        "secretScope",
        "source",
        "state",
      ]),
      can_rotate_in_place: value.canRotateInPlace,
      checked_at: value.checkedAt,
      credential:
        value.credential != null
          ? ScmCredentialCheckSerializer.serialize(value.credential)
          : value.credential,
      pod: value.pod != null ? ScmPodCheckSerializer.serialize(value.pod) : value.pod,
      provider: value.provider,
      refresh_observed: value.refreshObserved,
      refresh_requested_at: value.refreshRequestedAt,
      remint_error: value.remintError,
      remint_observed: value.remintObserved,
      remint_requested_at: value.remintRequestedAt,
      restart_observed: value.restartObserved,
      restart_requested_at: value.restartRequestedAt,
      scm_secret_id: value.scmSecretId,
      secret_bound_workstations: value.secretBoundWorkstations,
      secret_name: value.secretName,
      secret_scope:
        value.secretScope != null
          ? ScmSecretScopeSerializer.serialize(value.secretScope)
          : value.secretScope,
      source: ScmCredentialSourceSerializer.serialize(value.source),
      state: ScmCredentialStateSerializer.serialize(value.state),
    };
  },
};
