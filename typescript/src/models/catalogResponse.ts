// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CatalogRepositoryResponse,
  CatalogRepositoryResponseSerializer,
} from "./catalogRepositoryResponse.js";
/** The filtered catalog: repositories the caller may pull from. */
export interface CatalogResponse {
  repositories: CatalogRepositoryResponse[];
}

/** Converts `CatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogResponseSerializer = {
  parse(json: any): CatalogResponse {
    return {
      ...extraProperties(json, ["repositories"]),
      repositories: json["repositories"].map((item: any) =>
        CatalogRepositoryResponseSerializer.parse(item)
      ),
    };
  },

  serialize(value: CatalogResponse): any {
    return {
      ...extraProperties(value, ["repositories"]),
      repositories: value.repositories.map((item: any) =>
        CatalogRepositoryResponseSerializer.serialize(item)
      ),
    };
  },
};
