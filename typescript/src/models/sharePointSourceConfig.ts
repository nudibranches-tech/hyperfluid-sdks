// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** SharePoint source configuration. */
export interface SharePointSourceConfig {
  /** Application (client) ID of the app registration. */
  clientId: string;
  /** The application's client secret, as a literal. */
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
