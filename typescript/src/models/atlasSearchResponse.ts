// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): AtlasSearchResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "organization_content_available",
        "query",
        "results",
        "total",
      ]),
      organizationContentAvailable: decodeBoolean(
        json["organization_content_available"],
        path,
        "organization_content_available"
      ),
      query: decodeString(json["query"], path, "query"),
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          AtlasSearchResultSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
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
