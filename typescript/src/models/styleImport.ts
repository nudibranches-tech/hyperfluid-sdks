// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type CatalogStyle, CatalogStyleSerializer } from "./catalogStyle.js";
import { type MappedToken, MappedTokenSerializer } from "./mappedToken.js";

export interface StyleImport {
  mapped: MappedToken[];
  style: CatalogStyle;
}

/** Converts `StyleImport` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleImportSerializer = {
  parse(json: any, path = "$"): StyleImport {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mapped", "style"]),
      mapped: decodeList(
        json["mapped"],
        path,
        "mapped",
        (item: any, p: string, i: number) =>
          MappedTokenSerializer.parse(item, decodePath(p, i))
      ),
      style: CatalogStyleSerializer.parse(json["style"], decodePath(path, "style")),
    };
  },

  serialize(value: StyleImport): any {
    return {
      ...extraProperties(value, ["mapped", "style"]),
      mapped: value.mapped.map((item: any) => MappedTokenSerializer.serialize(item)),
      style: CatalogStyleSerializer.serialize(value.style),
    };
  },
};
