// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Resolved OAuth credentials for a service account, plus the contextual
 * fields (`org`, `org_id`, `api_url`) required by
 * `hfctl auth login --service-account`.
 *
 * This is the ONE wire shape for service-account credentials in this crate —
 * shared, verbatim, by two handlers:
 * - `download_service_account_handler` (user-facing, `GET
 *   /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`)
 * - `dev_workstations::internal_handlers::get_workstation_service_account_credentials`
 *   (operator-only, `GET
 *   /internal/orgs/{organization_id}/service-accounts/{service_account_id}/credentials`)
 *
 * Both routes appear in different OpenAPI documents (external vs internal)
 * but reference this same Rust type, so their schemas can never drift from
 * each other. `hf_bin_cli::commands::auth::ServiceAccountFile` is the CLI's
 * parse target for the JSON this struct serializes to (either downloaded by
 * hand from the console, or materialized into a dev workstation by the
 * operator) — see the compile-time shape guard next to that struct.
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
  parse(json: any): DownloadServiceAccountResponse {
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
      apiUrl: json["api_url"],
      authUri: json["auth_uri"],
      clientId: json["client_id"],
      clientSecret: json["client_secret"],
      issuer: json["issuer"],
      org: json["org"],
      orgId: json["org_id"],
      tokenUri: json["token_uri"],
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
