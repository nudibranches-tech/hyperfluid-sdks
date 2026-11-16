// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ScmCredentialState,
  ScmCredentialStateSerializer,
} from "./scmCredentialState.js";
/** What the forge says of a candidate token. Nothing is persisted. */
export interface ScmTokenVerification {
  expiresAt?: Date | null | undefined;
  login?: string | null | undefined;
  /**
   * The candidate belongs to another forge login than the one last recorded
   * for the stored secret.
   */
  loginChanged: boolean;
  missingScopes: string[];
  scopes?: string[] | null | undefined;
  state: ScmCredentialState | (string & {});
}

/** Converts `ScmTokenVerification` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmTokenVerificationSerializer = {
  parse(json: any, path = "$"): ScmTokenVerification {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "expires_at",
        "login",
        "login_changed",
        "missing_scopes",
        "scopes",
        "state",
      ]),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      login:
        json["login"] != null
          ? decodeString(json["login"], path, "login")
          : json["login"],
      loginChanged: decodeBoolean(json["login_changed"], path, "login_changed"),
      missingScopes: decodeList(
        json["missing_scopes"],
        path,
        "missing_scopes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scopes"],
      state: ScmCredentialStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ScmTokenVerification): any {
    return {
      ...extraProperties(value, [
        "expiresAt",
        "login",
        "loginChanged",
        "missingScopes",
        "scopes",
        "state",
      ]),
      expires_at: value.expiresAt,
      login: value.login,
      login_changed: value.loginChanged,
      missing_scopes: value.missingScopes,
      scopes: value.scopes,
      state: ScmCredentialStateSerializer.serialize(value.state),
    };
  },
};
