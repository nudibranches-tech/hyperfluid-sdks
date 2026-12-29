// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type IcebergColumnDefinition,
  IcebergColumnDefinitionSerializer,
} from "./icebergColumnDefinition.js";
import { type MedallionTier, MedallionTierSerializer } from "./medallionTier.js";
/** Request to create an Iceberg table. `columns` is required: a request without it gets a 400. */
export interface CreateIcebergTableMetadataRequest {
  columns?: IcebergColumnDefinition[] | null | undefined;
  /**
   * Ignored: the DDL is rendered from `columns`.
   *
   * @deprecated
   */
  ddlStatement?: string | null | undefined;
  description: string;
  medallionTier?: MedallionTier | null | undefined;
  partitionBy?: string[] | null | undefined;
  primaryKey?: string[] | null | undefined;
  /**
   * The schema's `id` as listed. The nil id listed for a schema the console
   * never registered is accepted along with `schema_name`.
   */
  schemaId: string;
  /** Required when `schema_id` is nil, ignored otherwise. */
  schemaName?: string | null | undefined;
  sortOrder?: string[] | null | undefined;
  tableName: string;
  tableProperties?: unknown | null | undefined;
}

/** Converts `CreateIcebergTableMetadataRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIcebergTableMetadataRequestSerializer = {
  parse(json: any, path = "$"): CreateIcebergTableMetadataRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "ddl_statement",
        "description",
        "medallion_tier",
        "partition_by",
        "primary_key",
        "schema_id",
        "schema_name",
        "sort_order",
        "table_name",
        "table_properties",
      ]),
      columns:
        json["columns"] != null
          ? decodeList(
              json["columns"],
              path,
              "columns",
              (item: any, p: string, i: number) =>
                IcebergColumnDefinitionSerializer.parse(item, decodePath(p, i))
            )
          : json["columns"],
      ddlStatement:
        json["ddl_statement"] != null
          ? decodeString(json["ddl_statement"], path, "ddl_statement")
          : json["ddl_statement"],
      description: decodeString(json["description"], path, "description"),
      medallionTier:
        json["medallion_tier"] != null
          ? MedallionTierSerializer.parse(
              json["medallion_tier"],
              decodePath(path, "medallion_tier")
            )
          : json["medallion_tier"],
      partitionBy:
        json["partition_by"] != null
          ? decodeList(
              json["partition_by"],
              path,
              "partition_by",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["partition_by"],
      primaryKey:
        json["primary_key"] != null
          ? decodeList(
              json["primary_key"],
              path,
              "primary_key",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["primary_key"],
      schemaId: decodeString(json["schema_id"], path, "schema_id"),
      schemaName:
        json["schema_name"] != null
          ? decodeString(json["schema_name"], path, "schema_name")
          : json["schema_name"],
      sortOrder:
        json["sort_order"] != null
          ? decodeList(
              json["sort_order"],
              path,
              "sort_order",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["sort_order"],
      tableName: decodeString(json["table_name"], path, "table_name"),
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
        "schemaName",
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
      schema_name: value.schemaName,
      sort_order: value.sortOrder,
      table_name: value.tableName,
      table_properties: value.tableProperties,
    };
  },
};
