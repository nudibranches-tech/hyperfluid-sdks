// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): UpdateIdentityProviderRequest {
    return {
      ...extraProperties(json, [
        "client_id",
        "client_secret",
        "display_name",
        "enabled",
        "oidc_base_url",
      ]),
      clientId: json["client_id"],
      clientSecret: json["client_secret"],
      displayName: json["display_name"],
      enabled: json["enabled"],
      oidcBaseUrl: json["oidc_base_url"],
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
