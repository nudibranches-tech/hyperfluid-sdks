// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): CatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["repositories"]),
      repositories: decodeList(
        json["repositories"],
        path,
        "repositories",
        (item: any, p: string, i: number) =>
          CatalogRepositoryResponseSerializer.parse(item, decodePath(p, i))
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
