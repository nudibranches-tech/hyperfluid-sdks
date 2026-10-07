// this file is @generated
import { extraProperties } from "../json.js";
import {
  type IdentityProviderKind,
  IdentityProviderKindSerializer,
} from "./identityProviderKind.js";

export interface CreateIdentityProviderRequest {
  alias: string;
  clientId: string;
  /** Required on create; pushed to Keycloak and never stored console-side. */
  clientSecret: string;
  displayName: string;
  enabled?: boolean | undefined;
  kind: IdentityProviderKind;
  /** Required when `kind` is `oidc`. */
  oidcBaseUrl?: string | null | undefined;
}

/** Converts `CreateIdentityProviderRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIdentityProviderRequestSerializer = {
  parse(json: any): CreateIdentityProviderRequest {
    return {
      ...extraProperties(json, [
        "alias",
        "client_id",
        "client_secret",
        "display_name",
        "enabled",
        "kind",
        "oidc_base_url",
      ]),
      alias: json["alias"],
      clientId: json["client_id"],
      clientSecret: json["client_secret"],
      displayName: json["display_name"],
      enabled: json["enabled"],
      kind: IdentityProviderKindSerializer.parse(json["kind"]),
      oidcBaseUrl: json["oidc_base_url"],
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
      ]),
      alias: value.alias,
      client_id: value.clientId,
      client_secret: value.clientSecret,
      display_name: value.displayName,
      enabled: value.enabled,
      kind: IdentityProviderKindSerializer.serialize(value.kind),
      oidc_base_url: value.oidcBaseUrl,
    };
  },
};
