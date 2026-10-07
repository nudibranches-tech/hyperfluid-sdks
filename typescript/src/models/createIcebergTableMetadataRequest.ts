// this file is @generated
import { extraProperties } from "../json.js";
import {
  type IcebergColumnDefinition,
  IcebergColumnDefinitionSerializer,
} from "./icebergColumnDefinition.js";
import { type MedallionTier, MedallionTierSerializer } from "./medallionTier.js";
/**
 * Request to create Iceberg table metadata.
 *
 * The modern flow is structured: the client sends `columns`,
 * `medallion_tier`, and optional partitioning/sort/properties; the backend
 * generates the DDL, executes it, saves metadata, and materializes the
 * TrinoTable CRD from the same structured input.
 *
 * `ddl_statement` is kept as an optional backward-compatibility field for
 * callers that still generate DDL client-side. When both are present,
 * structured fields win and `ddl_statement` is ignored.
 */
export interface CreateIcebergTableMetadataRequest {
  columns?: IcebergColumnDefinition[] | null | undefined;
  ddlStatement?: string | null | undefined;
  description: string;
  medallionTier?: MedallionTier | null | undefined;
  partitionBy?: string[] | null | undefined;
  primaryKey?: string[] | null | undefined;
  schemaId: string;
  sortOrder?: string[] | null | undefined;
  tableName: string;
  tableProperties?: unknown | null | undefined;
}

/** Converts `CreateIcebergTableMetadataRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIcebergTableMetadataRequestSerializer = {
  parse(json: any): CreateIcebergTableMetadataRequest {
    return {
      ...extraProperties(json, [
        "columns",
        "ddl_statement",
        "description",
        "medallion_tier",
        "partition_by",
        "primary_key",
        "schema_id",
        "sort_order",
        "table_name",
        "table_properties",
      ]),
      columns:
        json["columns"] != null
          ? json["columns"].map((item: any) =>
              IcebergColumnDefinitionSerializer.parse(item)
            )
          : json["columns"],
      ddlStatement: json["ddl_statement"],
      description: json["description"],
      medallionTier:
        json["medallion_tier"] != null
          ? MedallionTierSerializer.parse(json["medallion_tier"])
          : json["medallion_tier"],
      partitionBy: json["partition_by"],
      primaryKey: json["primary_key"],
      schemaId: json["schema_id"],
      sortOrder: json["sort_order"],
      tableName: json["table_name"],
      tableProperties: json["table_properties"],
    };
  },

  serialize(value: CreateIcebergTableMetadataRequest): any {
    return {
      ...extraProperties(value, [
        "columns",
        "ddlStatement",
        "description",
        "medallionTier",
        "partitionBy",
        "primaryKey",
        "schemaId",
        "sortOrder",
        "tableName",
        "tableProperties",
      ]),
      columns:
        value.columns != null
          ? value.columns.map((item: any) =>
              IcebergColumnDefinitionSerializer.serialize(item)
            )
          : value.columns,
      ddl_statement: value.ddlStatement,
      description: value.description,
      medallion_tier:
        value.medallionTier != null
          ? MedallionTierSerializer.serialize(value.medallionTier)
          : value.medallionTier,
      partition_by: value.partitionBy,
      primary_key: value.primaryKey,
      schema_id: value.schemaId,
      sort_order: value.sortOrder,
      table_name: value.tableName,
      table_properties: value.tableProperties,
    };
  },
};
