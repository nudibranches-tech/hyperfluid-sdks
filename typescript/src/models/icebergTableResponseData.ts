// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  source: ResourceSource;
  status?: CrdStatusSnapshot | null | undefined;
  tableName: string;
  updatedAt: Date;
}

/** Converts `IcebergTableResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergTableResponseDataSerializer = {
  parse(json: any): IcebergTableResponseData {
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
      annotations: json["annotations"],
      createdAt: parseDateTime(json["created_at"]),
      creatorId: json["creator_id"],
      dataContainerId: json["data_container_id"],
      ddlStatement: json["ddl_statement"],
      id: json["id"],
      medallionTier: json["medallion_tier"],
      schemaId: json["schema_id"],
      schemaName: json["schema_name"],
      source: ResourceSourceSerializer.parse(json["source"]),
      status:
        json["status"] != null
          ? CrdStatusSnapshotSerializer.parse(json["status"])
          : json["status"],
      tableName: json["table_name"],
      updatedAt: parseDateTime(json["updated_at"]),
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
