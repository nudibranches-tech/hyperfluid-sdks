// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AtlasSearchResult,
  AtlasSearchResultSerializer,
} from "./atlasSearchResult.js";

export interface AtlasSearchResponse {
  /** False when organization procedures could not be loaded; official results remain usable. */
  organizationContentAvailable: boolean;
  query: string;
  results: AtlasSearchResult[];
  total: number;
}

/** Converts `AtlasSearchResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasSearchResponseSerializer = {
  parse(json: any): AtlasSearchResponse {
    return {
      ...extraProperties(json, [
        "organization_content_available",
        "query",
        "results",
        "total",
      ]),
      organizationContentAvailable: json["organization_content_available"],
      query: json["query"],
      results: json["results"].map((item: any) =>
        AtlasSearchResultSerializer.parse(item)
      ),
      total: json["total"],
    };
  },

  serialize(value: AtlasSearchResponse): any {
    return {
      ...extraProperties(value, [
        "organizationContentAvailable",
        "query",
        "results",
        "total",
      ]),
      organization_content_available: value.organizationContentAvailable,
      query: value.query,
      results: value.results.map((item: any) =>
        AtlasSearchResultSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
