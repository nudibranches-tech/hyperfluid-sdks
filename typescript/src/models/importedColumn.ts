// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ImportColumnType, ImportColumnTypeSerializer } from "./importColumnType.js";

export interface ImportedColumn {
  dataType: ImportColumnType | (string & {});
  /** The column name in the table. */
  name: string;
  /** The header as it reads in the file. */
  sourceName: string;
}

/** Converts `ImportedColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportedColumnSerializer = {
  parse(json: any, path = "$"): ImportedColumn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_type", "name", "source_name"]),
      dataType: ImportColumnTypeSerializer.parse(
        json["data_type"],
        decodePath(path, "data_type")
      ),
      name: decodeString(json["name"], path, "name"),
      sourceName: decodeString(json["source_name"], path, "source_name"),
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
