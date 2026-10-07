// this file is @generated
import { extraProperties } from "../json.js";
import { type ImportColumnType, ImportColumnTypeSerializer } from "./importColumnType.js";

export interface ImportedColumn {
  dataType: ImportColumnType;
  /** The column name in the table. */
  name: string;
  /** The header as it reads in the file. */
  sourceName: string;
}

/** Converts `ImportedColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportedColumnSerializer = {
  parse(json: any): ImportedColumn {
    return {
      ...extraProperties(json, ["data_type", "name", "source_name"]),
      dataType: ImportColumnTypeSerializer.parse(json["data_type"]),
      name: json["name"],
      sourceName: json["source_name"],
    };
  },

  serialize(value: ImportedColumn): any {
    return {
      ...extraProperties(value, ["dataType", "name", "sourceName"]),
      data_type: ImportColumnTypeSerializer.serialize(value.dataType),
      name: value.name,
      source_name: value.sourceName,
    };
  },
};
