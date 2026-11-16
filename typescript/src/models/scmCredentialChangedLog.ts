// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ScmCredentialChangeAction,
  ScmCredentialChangeActionSerializer,
} from "./scmCredentialChangeAction.js";
/**
 * Audit payload for a change to a dev workstation's git credential. The actor
 * is the enclosing request's `oauth_id`.
 *
 * Never carries a token, a username or a base URL: only the ids of the
 * secrets involved and, when known, the forge logins, which are what a
 * reviewer needs to see that a credential moved to another identity.
 */
export interface ScmCredentialChangedLog {
  action: ScmCredentialChangeAction | (string & {});
  /**
   * `rotate` only: how many live workstations of the organization use the
   * secret. A count, never names.
   */
  boundWorkstations?: number | null | undefined;
  loginAfter?: string | null | undefined;
  /** `rotate` only: the login the console last verified for the secret. */
  loginBefore?: string | null | undefined;
  /** `replace` only: the secret the workstation was bound to before. */
  oldSecretId?: string | null | undefined;
  /**
   * The secret the workstation is bound to after the change (the rotated
   * secret for `rotate`). Absent for a minted token, which has none.
   */
  secretId?: string | null | undefined;
  /**
   * The workstation concerned. Absent on `rotate`, which acts on the
   * secret and so on every workstation bound to it.
   */
  workstationId?: string | null | undefined;
}

/** Converts `ScmCredentialChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmCredentialChangedLogSerializer = {
  parse(json: any, path = "$"): ScmCredentialChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "bound_workstations",
        "login_after",
        "login_before",
        "old_secret_id",
        "secret_id",
        "workstation_id",
      ]),
      action: ScmCredentialChangeActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      boundWorkstations:
        json["bound_workstations"] != null
          ? decodeInteger(json["bound_workstations"], path, "bound_workstations")
          : json["bound_workstations"],
      loginAfter:
        json["login_after"] != null
          ? decodeString(json["login_after"], path, "login_after")
          : json["login_after"],
      loginBefore:
        json["login_before"] != null
          ? decodeString(json["login_before"], path, "login_before")
          : json["login_before"],
      oldSecretId:
        json["old_secret_id"] != null
          ? decodeString(json["old_secret_id"], path, "old_secret_id")
          : json["old_secret_id"],
      secretId:
        json["secret_id"] != null
          ? decodeString(json["secret_id"], path, "secret_id")
          : json["secret_id"],
      workstationId:
        json["workstation_id"] != null
          ? decodeString(json["workstation_id"], path, "workstation_id")
          : json["workstation_id"],
    };
  },

  serialize(value: ScmCredentialChangedLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "boundWorkstations",
        "loginAfter",
        "loginBefore",
        "oldSecretId",
        "secretId",
        "workstationId",
      ]),
      action: ScmCredentialChangeActionSerializer.serialize(value.action),
      bound_workstations: value.boundWorkstations,
      login_after: value.loginAfter,
      login_before: value.loginBefore,
      old_secret_id: value.oldSecretId,
      secret_id: value.secretId,
      workstation_id: value.workstationId,
    };
  },
};
