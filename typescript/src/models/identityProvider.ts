// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type IdentityProviderKind,
  IdentityProviderKindSerializer,
} from "./identityProviderKind.js";
import { type SamlSettings, SamlSettingsSerializer } from "./samlSettings.js";
/**
 * A brokered identity provider as returned to API callers. The client secret
 * is deliberately absent — it is write-only and lives only in Keycloak.
 */
export interface IdentityProvider {
  /** Stable identifier and Keycloak alias (e.g. `github`). */
  alias: string;
  /** OAuth client ID; absent for a SAML provider. */
  clientId?: string | null | undefined;
  displayName: string;
  enabled: boolean;
  kind: IdentityProviderKind | (string & {});
  /**
   * Pushed into the organization by the platform administrator: shown, but
   * it cannot be edited or deleted here.
   */
  managedByPlatform: boolean;
  /** Issuer/base URL, present only for a custom OIDC provider. */
  oidcBaseUrl?: string | null | undefined;
  saml?: SamlSettings | null | undefined;
  /**
   * Disabled by the platform while one of its providers owns this
   * organization's sign-in; re-enabled by the platform when it lets go.
   */
  suspendedByPlatform: boolean;
}

/** Converts `IdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityProviderSerializer = {
  parse(json: any, path = "$"): IdentityProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alias",
        "client_id",
        "display_name",
        "enabled",
        "kind",
        "managed_by_platform",
        "oidc_base_url",
        "saml",
        "suspended_by_platform",
      ]),
      alias: decodeString(json["alias"], path, "alias"),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      kind: IdentityProviderKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      managedByPlatform: decodeBoolean(
        json["managed_by_platform"],
        path,
        "managed_by_platform"
      ),
      oidcBaseUrl:
        json["oidc_base_url"] != null
          ? decodeString(json["oidc_base_url"], path, "oidc_base_url")
          : json["oidc_base_url"],
      saml:
        json["saml"] != null
          ? SamlSettingsSerializer.parse(json["saml"], decodePath(path, "saml"))
          : json["saml"],
      suspendedByPlatform: decodeBoolean(
        json["suspended_by_platform"],
        path,
        "suspended_by_platform"
      ),
    };
  },

  serialize(value: IdentityProvider): any {
    return {
      ...extraProperties(value, [
        "alias",
        "clientId",
        "displayName",
        "enabled",
        "kind",
        "managedByPlatform",
        "oidcBaseUrl",
        "saml",
        "suspendedByPlatform",
      ]),
      alias: value.alias,
      client_id: value.clientId,
      display_name: value.displayName,
      enabled: value.enabled,
      kind: IdentityProviderKindSerializer.serialize(value.kind),
      managed_by_platform: value.managedByPlatform,
      oidc_base_url: value.oidcBaseUrl,
      saml:
        value.saml != null ? SamlSettingsSerializer.serialize(value.saml) : value.saml,
      suspended_by_platform: value.suspendedByPlatform,
    };
  },
};
