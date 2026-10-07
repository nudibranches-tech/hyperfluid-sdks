// this file is @generated
import { extraProperties } from "../json.js";

export interface AtlasSearchRequest {
  /** Filter before ranking and limiting results. */
  kind?: string | null | undefined;
  limit?: number | null | undefined;
  locale?: string | null | undefined;
  persona?: string | null | undefined;
  query: string;
  service?: string | null | undefined;
}

/** Converts `AtlasSearchRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasSearchRequestSerializer = {
  parse(json: any): AtlasSearchRequest {
    return {
      ...extraProperties(json, [
        "kind",
        "limit",
        "locale",
        "persona",
        "query",
        "service",
      ]),
      kind: json["kind"],
      limit: json["limit"],
      locale: json["locale"],
      persona: json["persona"],
      query: json["query"],
      service: json["service"],
    };
  },

  serialize(value: AtlasSearchRequest): any {
    return {
      ...extraProperties(value, [
        "kind",
        "limit",
        "locale",
        "persona",
        "query",
        "service",
      ]),
      kind: value.kind,
      limit: value.limit,
      locale: value.locale,
      persona: value.persona,
      query: value.query,
      service: value.service,
    };
  },
};
