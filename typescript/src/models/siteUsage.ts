// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Tokens and requests served by one site for one reason, in a window. */
export interface SiteUsage {
  inputTokens: number;
  outputTokens: number;
  requestCount: number;
  /**
   * `home`, `overflow_saturated`, `overflow_unhealthy`, `constraint` or
   * `fallback`. Absent like `site`.
   */
  routeReason?: string | null | undefined;
  /**
   * The site's public alias. Absent: usage the gateway did not attribute to
   * a site (federation off, or before it was turned on).
   */
  site?: string | null | undefined;
}

/** Converts `SiteUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const SiteUsageSerializer = {
  parse(json: any, path = "$"): SiteUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "input_tokens",
        "output_tokens",
        "request_count",
        "route_reason",
        "site",
      ]),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      routeReason:
        json["route_reason"] != null
          ? decodeString(json["route_reason"], path, "route_reason")
          : json["route_reason"],
      site:
        json["site"] != null ? decodeString(json["site"], path, "site") : json["site"],
    };
  },

  serialize(value: SiteUsage): any {
    return {
      ...extraProperties(value, [
        "inputTokens",
        "outputTokens",
        "requestCount",
        "routeReason",
        "site",
      ]),
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
      route_reason: value.routeReason,
      site: value.site,
    };
  },
};
