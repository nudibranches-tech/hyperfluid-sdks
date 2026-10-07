// this file is @generated
import { extraProperties } from "../json.js";
import {
  type IdentityProviderKind,
  IdentityProviderKindSerializer,
} from "./identityProviderKind.js";
/**
 * A brokered identity provider as returned to API callers. The client secret
 * is deliberately absent — it is write-only and lives only in Keycloak.
 */
export interface IdentityProvider {
  /** Stable identifier and Keycloak alias (e.g. `github`). */
  alias: string;
  clientId: string;
  displayName: string;
  enabled: boolean;
  kind: IdentityProviderKind;
  /** Issuer/base URL, present only for a custom OIDC provider. */
  oidcBaseUrl?: string | null | undefined;
}

/** Converts `IdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityProviderSerializer = {
  parse(json: any): IdentityProvider {
    return {
      ...extraProperties(json, [
        "alias",
        "client_id",
        "display_name",
        "enabled",
        "kind",
        "oidc_base_url",
      ]),
      alias: json["alias"],
      clientId: json["client_id"],
      displayName: json["display_name"],
      enabled: json["enabled"],
      kind: IdentityProviderKindSerializer.parse(json["kind"]),
      oidcBaseUrl: json["oidc_base_url"],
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
        "oidcBaseUrl",
      ]),
      alias: value.alias,
      client_id: value.clientId,
      display_name: value.displayName,
      enabled: value.enabled,
      kind: IdentityProviderKindSerializer.serialize(value.kind),
      oidc_base_url: value.oidcBaseUrl,
    };
  },
};
