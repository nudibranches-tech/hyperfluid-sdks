// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ServiceAccountCrdConfig {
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
      clientId: json["client_id"],
      description: json["description"],
      directAccessGrantsEnabled: json["direct_access_grants_enabled"],
      enabled: json["enabled"],
      publicClient: json["public_client"],
      ready: json["ready"],
      redirectUris: json["redirect_uris"],
      secretRotationPending: json["secret_rotation_pending"],
      serviceAccountsEnabled: json["service_accounts_enabled"],
      webOrigins: json["web_origins"],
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
