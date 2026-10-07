// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ResourceTierCatalogEntry,
  ResourceTierCatalogEntrySerializer,
} from "./resourceTierCatalogEntry.js";

export interface ResourceTierCatalogResponse {
  tiers: ResourceTierCatalogEntry[];
}

/** Converts `ResourceTierCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierCatalogResponseSerializer = {
  parse(json: any): ResourceTierCatalogResponse {
    return {
      ...extraProperties(json, ["tiers"]),
      tiers: json["tiers"].map((item: any) =>
        ResourceTierCatalogEntrySerializer.parse(item)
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
