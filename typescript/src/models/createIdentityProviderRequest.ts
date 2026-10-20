// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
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
      ]),
      alias: decodeString(json["alias"], path, "alias"),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret: decodeString(json["client_secret"], path, "client_secret"),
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
