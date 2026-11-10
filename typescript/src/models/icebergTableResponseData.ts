// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CrdStatusSnapshot,
  CrdStatusSnapshotSerializer,
} from "./crdStatusSnapshot.js";
import { type ResourceSource, ResourceSourceSerializer } from "./resourceSource.js";

export interface IcebergTableResponseData {
  /**
   * Metadata annotations copied from the CRD when `source = Crd`. The UI
   * surfaces well-known keys (e.g. `hyperfluid.nudibranches.tech/source`,
   * `hyperfluid.nudibranches.tech/pipeline`) as coloured badges.
   */
  annotations: { [key: string]: string };
  createdAt: Date;
  creatorId: string;
  dataContainerId: string;
  ddlStatement: string;
  id: string;
  medallionTier: string;
  schemaId: string;
  schemaName: string;
  source: ResourceSource | (string & {});
  status?: CrdStatusSnapshot | null | undefined;
  tableName: string;
  updatedAt: Date;
}

/** Converts `IcebergTableResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergTableResponseDataSerializer = {
  parse(json: any, path = "$"): IcebergTableResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "annotations",
        "created_at",
        "creator_id",
        "data_container_id",
        "ddl_statement",
        "id",
        "medallion_tier",
        "schema_id",
        "schema_name",
        "source",
        "status",
        "table_name",
        "updated_at",
      ]),
      annotations: decodeMap(
        json["annotations"],
        path,
        "annotations",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      creatorId: decodeString(json["creator_id"], path, "creator_id"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      ddlStatement: decodeString(json["ddl_statement"], path, "ddl_statement"),
      id: decodeString(json["id"], path, "id"),
      medallionTier: decodeString(json["medallion_tier"], path, "medallion_tier"),
      schemaId: decodeString(json["schema_id"], path, "schema_id"),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      source: ResourceSourceSerializer.parse(json["source"], decodePath(path, "source")),
      status:
        json["status"] != null
          ? CrdStatusSnapshotSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
      tableName: decodeString(json["table_name"], path, "table_name"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: IcebergTableResponseData): any {
    return {
      ...extraProperties(value, [
        "annotations",
        "createdAt",
        "creatorId",
        "dataContainerId",
        "ddlStatement",
        "id",
        "medallionTier",
        "schemaId",
        "schemaName",
        "source",
        "status",
        "tableName",
        "updatedAt",
      ]),
      annotations: value.annotations,
      created_at: value.createdAt,
      creator_id: value.creatorId,
      data_container_id: value.dataContainerId,
      ddl_statement: value.ddlStatement,
      id: value.id,
      medallion_tier: value.medallionTier,
      schema_id: value.schemaId,
      schema_name: value.schemaName,
      source: ResourceSourceSerializer.serialize(value.source),
      status:
        value.status != null
          ? CrdStatusSnapshotSerializer.serialize(value.status)
          : value.status,
      table_name: value.tableName,
      updated_at: value.updatedAt,
    };
  },
};
