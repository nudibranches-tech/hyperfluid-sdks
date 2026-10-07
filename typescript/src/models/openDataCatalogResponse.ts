// this file is @generated
import { extraProperties } from "../json.js";
import {
  type OpenDataDatasetResponse,
  OpenDataDatasetResponseSerializer,
} from "./openDataDatasetResponse.js";

export interface OpenDataCatalogResponse {
  datasets: OpenDataDatasetResponse[];
}

/** Converts `OpenDataCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataCatalogResponseSerializer = {
  parse(json: any): OpenDataCatalogResponse {
    return {
      ...extraProperties(json, ["datasets"]),
      datasets: json["datasets"].map((item: any) =>
        OpenDataDatasetResponseSerializer.parse(item)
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
