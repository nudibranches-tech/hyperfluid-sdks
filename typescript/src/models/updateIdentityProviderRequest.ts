// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface UpdateIdentityProviderRequest {
  clientId: string;
  /**
   * Optional on update — when omitted or empty, the secret already stored in
   * Keycloak is left untouched.
   */
  clientSecret?: string | null | undefined;
  displayName: string;
  enabled?: boolean | undefined;
  oidcBaseUrl?: string | null | undefined;
}

/** Converts `UpdateIdentityProviderRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateIdentityProviderRequestSerializer = {
  parse(json: any, path = "$"): UpdateIdentityProviderRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "client_secret",
        "display_name",
        "enabled",
        "oidc_base_url",
      ]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret:
        json["client_secret"] != null
          ? decodeString(json["client_secret"], path, "client_secret")
          : json["client_secret"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      oidcBaseUrl:
        json["oidc_base_url"] != null
          ? decodeString(json["oidc_base_url"], path, "oidc_base_url")
          : json["oidc_base_url"],
    };
  },

  serialize(value: UpdateIdentityProviderRequest): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "clientSecret",
        "displayName",
        "enabled",
        "oidcBaseUrl",
      ]),
      client_id: value.clientId,
      client_secret: value.clientSecret,
      display_name: value.displayName,
      enabled: value.enabled,
      oidc_base_url: value.oidcBaseUrl,
    };
  },
};
