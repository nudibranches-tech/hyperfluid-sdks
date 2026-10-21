// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): AtlasSearchRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "limit",
        "locale",
        "persona",
        "query",
        "service",
      ]),
      kind:
        json["kind"] != null ? decodeString(json["kind"], path, "kind") : json["kind"],
      limit:
        json["limit"] != null
          ? decodeInteger(json["limit"], path, "limit")
          : json["limit"],
      locale:
        json["locale"] != null
          ? decodeString(json["locale"], path, "locale")
          : json["locale"],
      persona:
        json["persona"] != null
          ? decodeString(json["persona"], path, "persona")
          : json["persona"],
      query: decodeString(json["query"], path, "query"),
      service:
        json["service"] != null
          ? decodeString(json["service"], path, "service")
          : json["service"],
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
