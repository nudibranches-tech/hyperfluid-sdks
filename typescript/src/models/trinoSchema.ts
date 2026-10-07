// this file is @generated
import { extraProperties } from "../json.js";
import { type HfTable, HfTableSerializer } from "./hfTable.js";

export interface TrinoSchema {
  schemaName: string;
  tables: HfTable[];
}

/** Converts `TrinoSchema` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoSchemaSerializer = {
  parse(json: any): TrinoSchema {
    return {
      ...extraProperties(json, ["schema_name", "tables"]),
      schemaName: json["schema_name"],
      tables: json["tables"].map((item: any) => HfTableSerializer.parse(item)),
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
