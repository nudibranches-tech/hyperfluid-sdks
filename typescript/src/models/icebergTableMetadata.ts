// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): IcebergTableMetadata {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      creatorId: decodeString(json["creator_id"], path, "creator_id"),
      ddlStatement: decodeString(json["ddl_statement"], path, "ddl_statement"),
      id: decodeString(json["id"], path, "id"),
      schemaId: decodeString(json["schema_id"], path, "schema_id"),
      tableName: decodeString(json["table_name"], path, "table_name"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
