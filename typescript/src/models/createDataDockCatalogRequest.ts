// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DataDockCatalogKind,
  DataDockCatalogKindSerializer,
} from "./dataDockCatalogKind.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Request body for `POST /api/v1/data-docks/{data_dock_id}/catalogs`. */
export interface CreateDataDockCatalogRequest {
  /**
   * `HFBucket` name that backs the Iceberg warehouse. Required when
   * `kind = Iceberg`; ignored for all other kinds.
   */
  bucketName?: string | null | undefined;
  /**
   * Organization secret holding the JSON credential bundle for a catalog
   * pointing at an **external** system. Required for every connector kind
   * the registry has a descriptor for, unless the kind is `Postgresql` and
   * `managed_postgresql_user_id` is given instead.
   */
  connectionSecretName?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  kind: DataDockCatalogKind;
  /**
   * Managed PostgreSQL user whose credentials back the catalog. Valid
   * **only** when `kind = Postgresql`, where it is one of the two accepted
   * credential sources (the other being `connection_secret_name`); passing
   * it for any other kind is a 400 rather than being ignored, so a
   * mistargeted request fails loudly instead of silently producing an
   * unconfigured catalog.
   */
  managedPostgresqlUserId?: string | null | undefined;
  /**
   * Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no
   * leading/trailing hyphens, ≤ 63 characters.
   */
  name: string;
  /**
   * Create the `bronze`, `silver` and `gold` medallion schemas once the
   * catalog is Ready (`false` when absent). Iceberg only: `true` for any
   * other kind is a 400.
   */
  scaffoldMedallionSchemas?: boolean | undefined;
}

/** Converts `CreateDataDockCatalogRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDataDockCatalogRequestSerializer = {
  parse(json: any, path = "$"): CreateDataDockCatalogRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "connection_secret_name",
        "egress",
        "kind",
        "managed_postgresql_user_id",
        "name",
        "scaffold_medallion_schemas",
      ]),
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      connectionSecretName:
        json["connection_secret_name"] != null
          ? decodeString(json["connection_secret_name"], path, "connection_secret_name")
          : json["connection_secret_name"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      kind: DataDockCatalogKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      managedPostgresqlUserId:
        json["managed_postgresql_user_id"] != null
          ? decodeString(
              json["managed_postgresql_user_id"],
              path,
              "managed_postgresql_user_id"
            )
          : json["managed_postgresql_user_id"],
      name: decodeString(json["name"], path, "name"),
      scaffoldMedallionSchemas:
        json["scaffold_medallion_schemas"] != null
          ? decodeBoolean(
              json["scaffold_medallion_schemas"],
              path,
              "scaffold_medallion_schemas"
            )
          : undefined,
    };
  },

  serialize(value: CreateDataDockCatalogRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "connectionSecretName",
        "egress",
        "kind",
        "managedPostgresqlUserId",
        "name",
        "scaffoldMedallionSchemas",
      ]),
      bucket_name: value.bucketName,
      connection_secret_name: value.connectionSecretName,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      kind: DataDockCatalogKindSerializer.serialize(value.kind),
      managed_postgresql_user_id: value.managedPostgresqlUserId,
      name: value.name,
      scaffold_medallion_schemas: value.scaffoldMedallionSchemas,
    };
  },
};
