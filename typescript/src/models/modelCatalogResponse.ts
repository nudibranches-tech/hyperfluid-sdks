// this file is @generated
import { extraProperties } from "../json.js";
import { type CatalogModel, CatalogModelSerializer } from "./catalogModel.js";

export interface ModelCatalogResponse {
  models: CatalogModel[];
  total: number;
  vendors: string[];
}

/** Converts `ModelCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelCatalogResponseSerializer = {
  parse(json: any): ModelCatalogResponse {
    return {
      ...extraProperties(json, ["models", "total", "vendors"]),
      models: json["models"].map((item: any) => CatalogModelSerializer.parse(item)),
      total: json["total"],
      vendors: json["vendors"],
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
