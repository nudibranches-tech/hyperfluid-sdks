// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type OpenDataDatasetResponse,
  OpenDataDatasetResponseSerializer,
} from "./openDataDatasetResponse.js";

export interface OpenDataCatalogResponse {
  datasets: OpenDataDatasetResponse[];
}

/** Converts `OpenDataCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataCatalogResponseSerializer = {
  parse(json: any, path = "$"): OpenDataCatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["datasets"]),
      datasets: decodeList(
        json["datasets"],
        path,
        "datasets",
        (item: any, p: string, i: number) =>
          OpenDataDatasetResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: OpenDataCatalogResponse): any {
    return {
      ...extraProperties(value, ["datasets"]),
      datasets: value.datasets.map((item: any) =>
        OpenDataDatasetResponseSerializer.serialize(item)
      ),
    };
  },
};
