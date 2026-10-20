// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TrinoSchema, TrinoSchemaSerializer } from "./trinoSchema.js";

export interface TrinoCatalog {
  catalogName: string;
  schemas: TrinoSchema[];
}

/** Converts `TrinoCatalog` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoCatalogSerializer = {
  parse(json: any, path = "$"): TrinoCatalog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_name", "schemas"]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      schemas: decodeList(
        json["schemas"],
        path,
        "schemas",
        (item: any, p: string, i: number) =>
          TrinoSchemaSerializer.parse(item, decodePath(p, i))
      ),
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
