// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AuthProvider, AuthProviderSerializer } from "./authProvider.js";
import { type OidcClientKind, OidcClientKindSerializer } from "./oidcClientKind.js";
/**
 * OIDC authentication for a container app.
 *
 * When present and `enabled`, the operator provisions an OIDC client in the
 * harbor's organization realm and injects its configuration into the pod as
 * environment variables (`OIDC_ISSUER_URL`, `OIDC_CLIENT_ID`, `OIDC_SCOPES`,
 * and — for `Confidential` clients — `OIDC_CLIENT_SECRET`). The container is
 * responsible for performing the OIDC flow itself against that config.
 *
 * The provisioned client is deleted when the app is removed or when `enabled`
 * flips to false.
 */
export interface AuthSpec {
  /**
   * Paths the identity provider may redirect back to, on each of the app's
   * hostnames (e.g. `/auth/callback`). Empty = any path on the app's own
   * hostnames.
   */
  callbackPaths?: string[] | undefined;
  clientKind?: OidcClientKind | undefined;
  /** Whether the operator provisions an OIDC client for this app. */
  enabled?: boolean | undefined;
  /**
   * Absolute redirect URIs accepted on top of the app's hostnames, e.g. a
   * local development callback.
   */
  extraRedirectUris?: string[] | undefined;
  provider?: AuthProvider | null | undefined;
}

/** Converts `AuthSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuthSpecSerializer = {
  parse(json: any, path = "$"): AuthSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "callbackPaths",
        "clientKind",
        "enabled",
        "extraRedirectUris",
        "provider",
      ]),
      callbackPaths:
        json["callbackPaths"] != null
          ? decodeList(
              json["callbackPaths"],
              path,
              "callbackPaths",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      clientKind:
        json["clientKind"] != null
          ? OidcClientKindSerializer.parse(
              json["clientKind"],
              decodePath(path, "clientKind")
            )
          : undefined,
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      extraRedirectUris:
        json["extraRedirectUris"] != null
          ? decodeList(
              json["extraRedirectUris"],
              path,
              "extraRedirectUris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      provider:
        json["provider"] != null
          ? AuthProviderSerializer.parse(json["provider"], decodePath(path, "provider"))
          : json["provider"],
    };
  },

  serialize(value: AuthSpec): any {
    return {
      ...extraProperties(value, [
        "callbackPaths",
        "clientKind",
        "enabled",
        "extraRedirectUris",
        "provider",
      ]),
      callbackPaths: value.callbackPaths,
      clientKind:
        value.clientKind != null
          ? OidcClientKindSerializer.serialize(value.clientKind)
          : undefined,
      enabled: value.enabled,
      extraRedirectUris: value.extraRedirectUris,
      provider:
        value.provider != null
          ? AuthProviderSerializer.serialize(value.provider)
          : value.provider,
    };
  },
};
