// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type HfTable, HfTableSerializer } from "./hfTable.js";

export interface TrinoSchema {
  schemaName: string;
  tables: HfTable[];
}

/** Converts `TrinoSchema` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoSchemaSerializer = {
  parse(json: any, path = "$"): TrinoSchema {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["schema_name", "tables"]),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tables: decodeList(
        json["tables"],
        path,
        "tables",
        (item: any, p: string, i: number) =>
          HfTableSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: TrinoSchema): any {
    return {
      ...extraProperties(value, ["schemaName", "tables"]),
      schema_name: value.schemaName,
      tables: value.tables.map((item: any) => HfTableSerializer.serialize(item)),
    };
  },
};
