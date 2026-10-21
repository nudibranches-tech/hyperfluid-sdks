// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ResourceTierCatalogEntry,
  ResourceTierCatalogEntrySerializer,
} from "./resourceTierCatalogEntry.js";

export interface ResourceTierCatalogResponse {
  tiers: ResourceTierCatalogEntry[];
}

/** Converts `ResourceTierCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierCatalogResponseSerializer = {
  parse(json: any, path = "$"): ResourceTierCatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tiers"]),
      tiers: decodeList(json["tiers"], path, "tiers", (item: any, p: string, i: number) =>
        ResourceTierCatalogEntrySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ResourceTierCatalogResponse): any {
    return {
      ...extraProperties(value, ["tiers"]),
      tiers: value.tiers.map((item: any) =>
        ResourceTierCatalogEntrySerializer.serialize(item)
      ),
    };
  },
};
