// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Resolved OAuth credentials for a service account, plus the contextual
 * fields (`org`, `org_id`, `api_url`) required by
 * `hfctl auth login --service-account`.
 */
export interface DownloadServiceAccountResponse {
  /**
   * Console API base URL the CLI should target (same value used to generate
   * the install script).
   */
  apiUrl: string;
  authUri: string;
  clientId: string;
  clientSecret: string;
  issuer: string;
  /**
   * Organization slug — lets `hfctl auth login --service-account` configure
   * the org automatically, no manual `hfctl config set` needed.
   */
  org: string;
  /** Organization UUID — cached client-side so hfctl skips the slug→id lookup. */
  orgId: string;
  tokenUri: string;
}

/** Converts `DownloadServiceAccountResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DownloadServiceAccountResponseSerializer = {
  parse(json: any, path = "$"): DownloadServiceAccountResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_url",
        "auth_uri",
        "client_id",
        "client_secret",
        "issuer",
        "org",
        "org_id",
        "token_uri",
      ]),
      apiUrl: decodeString(json["api_url"], path, "api_url"),
      authUri: decodeString(json["auth_uri"], path, "auth_uri"),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret: decodeString(json["client_secret"], path, "client_secret"),
      issuer: decodeString(json["issuer"], path, "issuer"),
      org: decodeString(json["org"], path, "org"),
      orgId: decodeString(json["org_id"], path, "org_id"),
      tokenUri: decodeString(json["token_uri"], path, "token_uri"),
    };
  },

  serialize(value: DownloadServiceAccountResponse): any {
    return {
      ...extraProperties(value, [
        "apiUrl",
        "authUri",
        "clientId",
        "clientSecret",
        "issuer",
        "org",
        "orgId",
        "tokenUri",
      ]),
      api_url: value.apiUrl,
      auth_uri: value.authUri,
      client_id: value.clientId,
      client_secret: value.clientSecret,
      issuer: value.issuer,
      org: value.org,
      org_id: value.orgId,
      token_uri: value.tokenUri,
    };
  },
};
