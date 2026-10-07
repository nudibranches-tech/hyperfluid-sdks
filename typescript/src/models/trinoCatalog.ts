// this file is @generated
import { extraProperties } from "../json.js";
import { type TrinoSchema, TrinoSchemaSerializer } from "./trinoSchema.js";

export interface TrinoCatalog {
  catalogName: string;
  schemas: TrinoSchema[];
}

/** Converts `TrinoCatalog` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoCatalogSerializer = {
  parse(json: any): TrinoCatalog {
    return {
      ...extraProperties(json, ["catalog_name", "schemas"]),
      catalogName: json["catalog_name"],
      schemas: json["schemas"].map((item: any) => TrinoSchemaSerializer.parse(item)),
    };
  },

  serialize(value: TrinoCatalog): any {
    return {
      ...extraProperties(value, ["catalogName", "schemas"]),
      catalog_name: value.catalogName,
      schemas: value.schemas.map((item: any) => TrinoSchemaSerializer.serialize(item)),
    };
  },
};
