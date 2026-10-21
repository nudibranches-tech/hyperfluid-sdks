// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/**
 * SharePoint source configuration.
 *
 * The connector authenticates as an Entra ID (Azure AD) **application**, not as
 * a user: the client-credentials grant against the tenant's token endpoint,
 * exchanged for a Microsoft Graph token. That is the only shape that survives
 * an unattended nightly run, since it involves no refresh token to expire and
 * no user whose password rotation stops the pipeline.
 *
 * The app registration needs the `Sites.Read.All` application permission with
 * tenant admin consent — or, better scoped, `Sites.Selected` plus a per-site
 * grant on just the libraries being ingested.
 */
export interface SharePointSourceConfig {
  /** Application (client) ID of the app registration. */
  clientId: string;
  /**
   * The application's client secret, as a literal.
   *
   * Optional, and mutually exclusive with `client_secret_secret`: exactly one
   * of the two is required. Present at all only so a caller with no secret
   * manager entry can still create a connector; the reference form is the one
   * the console sends, and the only one that keeps the credential out of the
   * pipeline document.
   */
  clientSecret?: string | null | undefined;
  clientSecretSecret?: SecretRef | null | undefined;
  /**
   * Document library to ingest, by its display name ("Documents", "Dossiers
   * patients"). Omit it for the site's default library.
   */
  driveName?: string | null | undefined;
  /**
   * Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
   * whole library.
   */
  prefix?: string | null | undefined;
  /**
   * The site to read, as its browser URL:
   * `https://contoso.sharepoint.com/sites/Documents`.
   *
   * Taken as a URL rather than a Graph site id because the URL is what a user
   * can copy out of their address bar, and the id is what no one can find.
   * The connector resolves one to the other at run time.
   */
  siteUrl: string;
  /** Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`). */
  tenantId: string;
}

/** Converts `SharePointSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const SharePointSourceConfigSerializer = {
  parse(json: any, path = "$"): SharePointSourceConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "client_secret",
        "client_secret_secret",
        "drive_name",
        "prefix",
        "site_url",
        "tenant_id",
      ]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret:
        json["client_secret"] != null
          ? decodeString(json["client_secret"], path, "client_secret")
          : json["client_secret"],
      clientSecretSecret:
        json["client_secret_secret"] != null
          ? SecretRefSerializer.parse(
              json["client_secret_secret"],
              decodePath(path, "client_secret_secret")
            )
          : json["client_secret_secret"],
      driveName:
        json["drive_name"] != null
          ? decodeString(json["drive_name"], path, "drive_name")
          : json["drive_name"],
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      siteUrl: decodeString(json["site_url"], path, "site_url"),
      tenantId: decodeString(json["tenant_id"], path, "tenant_id"),
    };
  },

  serialize(value: SharePointSourceConfig): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "clientSecret",
        "clientSecretSecret",
        "driveName",
        "prefix",
        "siteUrl",
        "tenantId",
      ]),
      client_id: value.clientId,
      client_secret: value.clientSecret,
      client_secret_secret:
        value.clientSecretSecret != null
          ? SecretRefSerializer.serialize(value.clientSecretSecret)
          : value.clientSecretSecret,
      drive_name: value.driveName,
      prefix: value.prefix,
      site_url: value.siteUrl,
      tenant_id: value.tenantId,
    };
  },
};
