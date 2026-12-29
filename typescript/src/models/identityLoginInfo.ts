// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type IdentityLoginEndpoint,
  IdentityLoginEndpointSerializer,
} from "./identityLoginEndpoint.js";
import {
  type IdentityLoginLevel,
  IdentityLoginLevelSerializer,
} from "./identityLoginLevel.js";
import {
  type IdentityLoginUnavailableReason,
  IdentityLoginUnavailableReasonSerializer,
} from "./identityLoginUnavailableReason.js";
import {
  type IdentityRoleState,
  IdentityRoleStateSerializer,
} from "./identityRoleState.js";
import {
  type TemporaryPasswordInfo,
  TemporaryPasswordInfoSerializer,
} from "./temporaryPasswordInfo.js";
/** Signing in to one database with the organization account, for the caller. */
export interface IdentityLoginInfo {
  /** The organization's `managed_postgresql_identity_login` security rule. */
  allowedByRule: boolean;
  /** Whether the database can offer it: `false` comes with a reason. */
  available: boolean;
  /** The certificate authority of the server, to verify it with. */
  caPem?: string | null | undefined;
  /**
   * A libpq connection string for the caller, once the role is ready. It
   * holds no secret, and expects `ca_pem` in the file `sslrootcert` names.
   * Absent while a temporary password is in force.
   */
  conninfo?: string | null | undefined;
  database: string;
  /** Whether the database asks for it (`identity_login` on the database). */
  enabled: boolean;
  endpoints: IdentityLoginEndpoint[];
  level?: (IdentityLoginLevel | (string & {})) | null | undefined;
  oauthClientId: string;
  oauthIssuer: string;
  oauthScope: string;
  /**
   * The servers do not take the sign-in yet: the platform checks its
   * validator, or they restart with it.
   */
  preparing: boolean;
  /**
   * The database was not brought in line for some minutes: an access taken
   * away meanwhile may still be open in connections already made.
   */
  revocationStale: boolean;
  /** The caller's database role, once enrolled. */
  roleName?: string | null | undefined;
  roleState: IdentityRoleState | (string & {});
  temporaryPassword: TemporaryPasswordInfo;
  unavailableReason?: (IdentityLoginUnavailableReason | (string & {})) | null | undefined;
}

/** Converts `IdentityLoginInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityLoginInfoSerializer = {
  parse(json: any, path = "$"): IdentityLoginInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_by_rule",
        "available",
        "ca_pem",
        "conninfo",
        "database",
        "enabled",
        "endpoints",
        "level",
        "oauth_client_id",
        "oauth_issuer",
        "oauth_scope",
        "preparing",
        "revocation_stale",
        "role_name",
        "role_state",
        "temporary_password",
        "unavailable_reason",
      ]),
      allowedByRule: decodeBoolean(json["allowed_by_rule"], path, "allowed_by_rule"),
      available: decodeBoolean(json["available"], path, "available"),
      caPem:
        json["ca_pem"] != null
          ? decodeString(json["ca_pem"], path, "ca_pem")
          : json["ca_pem"],
      conninfo:
        json["conninfo"] != null
          ? decodeString(json["conninfo"], path, "conninfo")
          : json["conninfo"],
      database: decodeString(json["database"], path, "database"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      endpoints: decodeList(
        json["endpoints"],
        path,
        "endpoints",
        (item: any, p: string, i: number) =>
          IdentityLoginEndpointSerializer.parse(item, decodePath(p, i))
      ),
      level:
        json["level"] != null
          ? IdentityLoginLevelSerializer.parse(json["level"], decodePath(path, "level"))
          : json["level"],
      oauthClientId: decodeString(json["oauth_client_id"], path, "oauth_client_id"),
      oauthIssuer: decodeString(json["oauth_issuer"], path, "oauth_issuer"),
      oauthScope: decodeString(json["oauth_scope"], path, "oauth_scope"),
      preparing: decodeBoolean(json["preparing"], path, "preparing"),
      revocationStale: decodeBoolean(json["revocation_stale"], path, "revocation_stale"),
      roleName:
        json["role_name"] != null
          ? decodeString(json["role_name"], path, "role_name")
          : json["role_name"],
      roleState: IdentityRoleStateSerializer.parse(
        json["role_state"],
        decodePath(path, "role_state")
      ),
      temporaryPassword: TemporaryPasswordInfoSerializer.parse(
        json["temporary_password"],
        decodePath(path, "temporary_password")
      ),
      unavailableReason:
        json["unavailable_reason"] != null
          ? IdentityLoginUnavailableReasonSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: IdentityLoginInfo): any {
    return {
      ...extraProperties(value, [
        "allowedByRule",
        "available",
        "caPem",
        "conninfo",
        "database",
        "enabled",
        "endpoints",
        "level",
        "oauthClientId",
        "oauthIssuer",
        "oauthScope",
        "preparing",
        "revocationStale",
        "roleName",
        "roleState",
        "temporaryPassword",
        "unavailableReason",
      ]),
      allowed_by_rule: value.allowedByRule,
      available: value.available,
      ca_pem: value.caPem,
      conninfo: value.conninfo,
      database: value.database,
      enabled: value.enabled,
      endpoints: value.endpoints.map((item: any) =>
        IdentityLoginEndpointSerializer.serialize(item)
      ),
      level:
        value.level != null
          ? IdentityLoginLevelSerializer.serialize(value.level)
          : value.level,
      oauth_client_id: value.oauthClientId,
      oauth_issuer: value.oauthIssuer,
      oauth_scope: value.oauthScope,
      preparing: value.preparing,
      revocation_stale: value.revocationStale,
      role_name: value.roleName,
      role_state: IdentityRoleStateSerializer.serialize(value.roleState),
      temporary_password: TemporaryPasswordInfoSerializer.serialize(
        value.temporaryPassword
      ),
      unavailable_reason:
        value.unavailableReason != null
          ? IdentityLoginUnavailableReasonSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
