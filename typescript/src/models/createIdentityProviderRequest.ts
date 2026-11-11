// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type IdentityProviderKind,
  IdentityProviderKindSerializer,
} from "./identityProviderKind.js";
import { type SamlSettings, SamlSettingsSerializer } from "./samlSettings.js";

export interface CreateIdentityProviderRequest {
  alias: string;
  /** Required for `github`, `google` and `oidc`; must be absent for `saml`. */
  clientId?: string | null | undefined;
  /**
   * Required for `github`, `google` and `oidc`; pushed to Keycloak and never
   * stored console-side. Must be absent for `saml`.
   */
  clientSecret?: string | null | undefined;
  displayName: string;
  enabled?: boolean | undefined;
  kind: IdentityProviderKind;
  /** Required when `kind` is `oidc`. */
  oidcBaseUrl?: string | null | undefined;
  saml?: SamlSettings | null | undefined;
}

/** Converts `CreateIdentityProviderRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIdentityProviderRequestSerializer = {
  parse(json: any, path = "$"): CreateIdentityProviderRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alias",
        "client_id",
        "client_secret",
        "display_name",
        "enabled",
        "kind",
        "oidc_base_url",
        "saml",
      ]),
      alias: decodeString(json["alias"], path, "alias"),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      clientSecret:
        json["client_secret"] != null
          ? decodeString(json["client_secret"], path, "client_secret")
          : json["client_secret"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      kind: IdentityProviderKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      oidcBaseUrl:
        json["oidc_base_url"] != null
          ? decodeString(json["oidc_base_url"], path, "oidc_base_url")
          : json["oidc_base_url"],
      saml:
        json["saml"] != null
          ? SamlSettingsSerializer.parse(json["saml"], decodePath(path, "saml"))
          : json["saml"],
    };
  },

  serialize(value: CreateIdentityProviderRequest): any {
    return {
      ...extraProperties(value, [
        "alias",
        "clientId",
        "clientSecret",
        "displayName",
        "enabled",
        "kind",
        "oidcBaseUrl",
        "saml",
      ]),
      alias: value.alias,
      client_id: value.clientId,
      client_secret: value.clientSecret,
      display_name: value.displayName,
      enabled: value.enabled,
      kind: IdentityProviderKindSerializer.serialize(value.kind),
      oidc_base_url: value.oidcBaseUrl,
      saml:
        value.saml != null ? SamlSettingsSerializer.serialize(value.saml) : value.saml,
    };
  },
};
