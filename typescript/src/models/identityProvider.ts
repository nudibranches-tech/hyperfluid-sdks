// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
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
  kind: IdentityProviderKind | (string & {});
  /** Issuer/base URL, present only for a custom OIDC provider. */
  oidcBaseUrl?: string | null | undefined;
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
        "oidc_base_url",
      ]),
      alias: decodeString(json["alias"], path, "alias"),
      clientId: decodeString(json["client_id"], path, "client_id"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      kind: IdentityProviderKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      oidcBaseUrl:
        json["oidc_base_url"] != null
          ? decodeString(json["oidc_base_url"], path, "oidc_base_url")
          : json["oidc_base_url"],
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
