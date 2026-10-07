// this file is @generated
import { extraProperties } from "../json.js";

export interface CloneIcebergTableRequestBody {
  sourceSchemaName: string;
  sourceTableName: string;
  targetSchemaName: string;
  targetTableName: string;
}

/** Converts `CloneIcebergTableRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CloneIcebergTableRequestBodySerializer = {
  parse(json: any): CloneIcebergTableRequestBody {
    return {
      ...extraProperties(json, [
        "source_schema_name",
        "source_table_name",
        "target_schema_name",
        "target_table_name",
      ]),
      sourceSchemaName: json["source_schema_name"],
      sourceTableName: json["source_table_name"],
      targetSchemaName: json["target_schema_name"],
      targetTableName: json["target_table_name"],
    };
  },

  serialize(value: CloneIcebergTableRequestBody): any {
    return {
      ...extraProperties(value, [
        "sourceSchemaName",
        "sourceTableName",
        "targetSchemaName",
        "targetTableName",
      ]),
      source_schema_name: value.sourceSchemaName,
      source_table_name: value.sourceTableName,
      target_schema_name: value.targetSchemaName,
      target_table_name: value.targetTableName,
    };
  },
};
