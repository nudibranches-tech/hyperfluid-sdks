// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ScmCredentialState,
  ScmCredentialStateSerializer,
} from "./scmCredentialState.js";
import {
  type ScmRepositoryAccess,
  ScmRepositoryAccessSerializer,
} from "./scmRepositoryAccess.js";

export interface ScmCredentialCheck {
  expiresAt?: Date | null | undefined;
  /** The forge's HTTP status, when it answered. */
  httpStatus?: number | null | undefined;
  login?: string | null | undefined;
  missingScopes: string[];
  repositories: ScmRepositoryAccess[];
  scopes?: string[] | null | undefined;
  /** GitHub says the token must be authorised for the organisation's SSO. */
  ssoRequired: boolean;
  state: ScmCredentialState | (string & {});
}

/** Converts `ScmCredentialCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmCredentialCheckSerializer = {
  parse(json: any, path = "$"): ScmCredentialCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "expires_at",
        "http_status",
        "login",
        "missing_scopes",
        "repositories",
        "scopes",
        "sso_required",
        "state",
      ]),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      httpStatus:
        json["http_status"] != null
          ? decodeInteger(json["http_status"], path, "http_status")
          : json["http_status"],
      login:
        json["login"] != null
          ? decodeString(json["login"], path, "login")
          : json["login"],
      missingScopes: decodeList(
        json["missing_scopes"],
        path,
        "missing_scopes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      repositories: decodeList(
        json["repositories"],
        path,
        "repositories",
        (item: any, p: string, i: number) =>
          ScmRepositoryAccessSerializer.parse(item, decodePath(p, i))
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
      ssoRequired: decodeBoolean(json["sso_required"], path, "sso_required"),
      state: ScmCredentialStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ScmCredentialCheck): any {
    return {
      ...extraProperties(value, [
        "expiresAt",
        "httpStatus",
        "login",
        "missingScopes",
        "repositories",
        "scopes",
        "ssoRequired",
        "state",
      ]),
      expires_at: value.expiresAt,
      http_status: value.httpStatus,
      login: value.login,
      missing_scopes: value.missingScopes,
      repositories: value.repositories.map((item: any) =>
        ScmRepositoryAccessSerializer.serialize(item)
      ),
      scopes: value.scopes,
      sso_required: value.ssoRequired,
      state: ScmCredentialStateSerializer.serialize(value.state),
    };
  },
};
