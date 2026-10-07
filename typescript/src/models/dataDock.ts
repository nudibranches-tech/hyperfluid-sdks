// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type DataDockKind, DataDockKindSerializer } from "./dataDockKind.js";
import { type DataDockStatus, DataDockStatusSerializer } from "./dataDockStatus.js";
import { type TrinoMetadata, TrinoMetadataSerializer } from "./trinoMetadata.js";

export interface DataDock {
  catalog?: TrinoMetadata | null | undefined;
  description: string;
  harborId: string;
  host: string;
  id: string;
  /**
   * internal_host and internal_port composes the address to reach the data dock from inside the cluster.
   * This is mainly used for introspection
   */
  internalHost?: string | null | undefined;
  internalPort?: number | null | undefined;
  kind: DataDockKind;
  /**
   * JWT `sub` of the dock's maintenance service account — the identity
   * Iceberg table maintenance authenticates as, and nothing else does.
   *
   * The `sub` rather than the client id because that is what Trino makes the
   * principal, so it is what OPA matches on `input.context.identity.user`
   * and what a resource-group selector on `user` can name. `None` until the
   * operator has reconciled the dock since the identity was introduced.
   */
  maintenanceIdentitySubject?: string | null | undefined;
  name: string;
  opaUri?: string | null | undefined;
  /** This is i16 to match the sqlx type for port but this should never be negative (constraints are already in place in the db) */
  port: number;
  refreshInterval: number;
  refreshedAt?: Date | null | undefined;
  serviceAccountId: string;
  serviceAccountSecret: string;
  slug: string;
  status: DataDockStatus;
  /**
   * token issuer endpoint is the url to get
   * the token related to the service account
   */
  tokenIssuerEndpoint: string;
}

/** Converts `DataDock` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSerializer = {
  parse(json: any): DataDock {
    return {
      ...extraProperties(json, [
        "catalog",
        "description",
        "harbor_id",
        "host",
        "id",
        "internal_host",
        "internal_port",
        "kind",
        "maintenance_identity_subject",
        "name",
        "opa_uri",
        "port",
        "refresh_interval",
        "refreshed_at",
        "service_account_id",
        "service_account_secret",
        "slug",
        "status",
        "token_issuer_endpoint",
      ]),
      catalog:
        json["catalog"] != null
          ? TrinoMetadataSerializer.parse(json["catalog"])
          : json["catalog"],
      description: json["description"],
      harborId: json["harbor_id"],
      host: json["host"],
      id: json["id"],
      internalHost: json["internal_host"],
      internalPort: json["internal_port"],
      kind: DataDockKindSerializer.parse(json["kind"]),
      maintenanceIdentitySubject: json["maintenance_identity_subject"],
      name: json["name"],
      opaUri: json["opa_uri"],
      port: json["port"],
      refreshInterval: json["refresh_interval"],
      refreshedAt:
        json["refreshed_at"] != null
          ? parseDateTime(json["refreshed_at"])
          : json["refreshed_at"],
      serviceAccountId: json["service_account_id"],
      serviceAccountSecret: json["service_account_secret"],
      slug: json["slug"],
      status: DataDockStatusSerializer.parse(json["status"]),
      tokenIssuerEndpoint: json["token_issuer_endpoint"],
    };
  },

  serialize(value: DataDock): any {
    return {
      ...extraProperties(value, [
        "catalog",
        "description",
        "harborId",
        "host",
        "id",
        "internalHost",
        "internalPort",
        "kind",
        "maintenanceIdentitySubject",
        "name",
        "opaUri",
        "port",
        "refreshInterval",
        "refreshedAt",
        "serviceAccountId",
        "serviceAccountSecret",
        "slug",
        "status",
        "tokenIssuerEndpoint",
      ]),
      catalog:
        value.catalog != null
          ? TrinoMetadataSerializer.serialize(value.catalog)
          : value.catalog,
      description: value.description,
      harbor_id: value.harborId,
      host: value.host,
      id: value.id,
      internal_host: value.internalHost,
      internal_port: value.internalPort,
      kind: DataDockKindSerializer.serialize(value.kind),
      maintenance_identity_subject: value.maintenanceIdentitySubject,
      name: value.name,
      opa_uri: value.opaUri,
      port: value.port,
      refresh_interval: value.refreshInterval,
      refreshed_at: value.refreshedAt,
      service_account_id: value.serviceAccountId,
      service_account_secret: value.serviceAccountSecret,
      slug: value.slug,
      status: DataDockStatusSerializer.serialize(value.status),
      token_issuer_endpoint: value.tokenIssuerEndpoint,
    };
  },
};
