// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CatalogModel, CatalogModelSerializer } from "./catalogModel.js";

export interface ModelCatalogResponse {
  models: CatalogModel[];
  total: number;
  vendors: string[];
}

/** Converts `ModelCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelCatalogResponseSerializer = {
  parse(json: any, path = "$"): ModelCatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["models", "total", "vendors"]),
      models: decodeList(
        json["models"],
        path,
        "models",
        (item: any, p: string, i: number) =>
          CatalogModelSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
      vendors: decodeList(
        json["vendors"],
        path,
        "vendors",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ModelCatalogResponse): any {
    return {
      ...extraProperties(value, ["models", "total", "vendors"]),
      models: value.models.map((item: any) => CatalogModelSerializer.serialize(item)),
      total: value.total,
      vendors: value.vendors,
    };
  },
};
