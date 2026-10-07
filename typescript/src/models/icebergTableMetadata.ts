// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** Iceberg table metadata stored in Hyperfluid */
export interface IcebergTableMetadata {
  createdAt: Date;
  creatorId: string;
  ddlStatement: string;
  id: string;
  schemaId: string;
  tableName: string;
  updatedAt: Date;
}

/** Converts `IcebergTableMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergTableMetadataSerializer = {
  parse(json: any): IcebergTableMetadata {
    return {
      ...extraProperties(json, [
        "created_at",
        "creator_id",
        "ddl_statement",
        "id",
        "schema_id",
        "table_name",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      creatorId: json["creator_id"],
      ddlStatement: json["ddl_statement"],
      id: json["id"],
      schemaId: json["schema_id"],
      tableName: json["table_name"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: IcebergTableMetadata): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "creatorId",
        "ddlStatement",
        "id",
        "schemaId",
        "tableName",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      creator_id: value.creatorId,
      ddl_statement: value.ddlStatement,
      id: value.id,
      schema_id: value.schemaId,
      table_name: value.tableName,
      updated_at: value.updatedAt,
    };
  },
};
