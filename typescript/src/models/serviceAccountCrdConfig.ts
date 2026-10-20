// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Keycloak-client settings read back from the `ServiceAccount` CRD, for the
 * console's configuration screen. These live only on the CRD — the console
 * database row carries identity and credentials, not client settings.
 */
export interface ServiceAccountCrdConfig {
  clientId: string;
  description?: string | null | undefined;
  directAccessGrantsEnabled: boolean;
  enabled: boolean;
  /**
   * `true` means a browser-flow (public) client that authenticates without a
   * secret. Such an account has no downloadable credentials.
   */
  publicClient: boolean;
  /** `true` once the operator has reconciled the spec into Keycloak. */
  ready: boolean;
  redirectUris: string[];
  /** Set while a requested secret rotation has not been applied yet. */
  secretRotationPending: boolean;
  serviceAccountsEnabled: boolean;
  webOrigins: string[];
}

/** Converts `ServiceAccountCrdConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountCrdConfigSerializer = {
  parse(json: any, path = "$"): ServiceAccountCrdConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "description",
        "direct_access_grants_enabled",
        "enabled",
        "public_client",
        "ready",
        "redirect_uris",
        "secret_rotation_pending",
        "service_accounts_enabled",
        "web_origins",
      ]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      directAccessGrantsEnabled: decodeBoolean(
        json["direct_access_grants_enabled"],
        path,
        "direct_access_grants_enabled"
      ),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      publicClient: decodeBoolean(json["public_client"], path, "public_client"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      redirectUris: decodeList(
        json["redirect_uris"],
        path,
        "redirect_uris",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      secretRotationPending: decodeBoolean(
        json["secret_rotation_pending"],
        path,
        "secret_rotation_pending"
      ),
      serviceAccountsEnabled: decodeBoolean(
        json["service_accounts_enabled"],
        path,
        "service_accounts_enabled"
      ),
      webOrigins: decodeList(
        json["web_origins"],
        path,
        "web_origins",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ServiceAccountCrdConfig): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "description",
        "directAccessGrantsEnabled",
        "enabled",
        "publicClient",
        "ready",
        "redirectUris",
        "secretRotationPending",
        "serviceAccountsEnabled",
        "webOrigins",
      ]),
      client_id: value.clientId,
      description: value.description,
      direct_access_grants_enabled: value.directAccessGrantsEnabled,
      enabled: value.enabled,
      public_client: value.publicClient,
      ready: value.ready,
      redirect_uris: value.redirectUris,
      secret_rotation_pending: value.secretRotationPending,
      service_accounts_enabled: value.serviceAccountsEnabled,
      web_origins: value.webOrigins,
    };
  },
};
