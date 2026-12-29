// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * Wire shape of `ModelSite` with the share as a percentage, so the console
 * does not format a fraction.
 */
export interface ModelSiteView {
  backendsReady: number;
  backendsTotal: number;
  /**
   * Whether every backend of the site for this model partitions its prompt
   * cache per organization, as a probe verified: `true` when
   * all are verified, `false` when one is not, `null` when the console
   * cannot tell (the gateway did not answer, or lists no backend of the
   * site for the model). Read from the gateway's cache isolation state.
   * Carries no endpoint and no backend name.
   */
  cacheIsolated?: boolean | null | undefined;
  certifications: string[];
  country?: string | null | undefined;
  displayName?: string | null | undefined;
  home: boolean;
  /** Percent of the site's capacity other organizations may hold, 0 to 100. */
  lendablePercent?: number | null | undefined;
  reachable: boolean;
  region?: string | null | undefined;
  site: string;
}

/** Converts `ModelSiteView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelSiteViewSerializer = {
  parse(json: any, path = "$"): ModelSiteView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backends_ready",
        "backends_total",
        "cache_isolated",
        "certifications",
        "country",
        "display_name",
        "home",
        "lendable_percent",
        "reachable",
        "region",
        "site",
      ]),
      backendsReady: decodeInteger(json["backends_ready"], path, "backends_ready"),
      backendsTotal: decodeInteger(json["backends_total"], path, "backends_total"),
      cacheIsolated:
        json["cache_isolated"] != null
          ? decodeBoolean(json["cache_isolated"], path, "cache_isolated")
          : json["cache_isolated"],
      certifications: decodeList(
        json["certifications"],
        path,
        "certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      country:
        json["country"] != null
          ? decodeString(json["country"], path, "country")
          : json["country"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      home: decodeBoolean(json["home"], path, "home"),
      lendablePercent:
        json["lendable_percent"] != null
          ? decodeInteger(json["lendable_percent"], path, "lendable_percent")
          : json["lendable_percent"],
      reachable: decodeBoolean(json["reachable"], path, "reachable"),
      region:
        json["region"] != null
          ? decodeString(json["region"], path, "region")
          : json["region"],
      site: decodeString(json["site"], path, "site"),
    };
  },

  serialize(value: ModelSiteView): any {
    return {
      ...extraProperties(value, [
        "backendsReady",
        "backendsTotal",
        "cacheIsolated",
        "certifications",
        "country",
        "displayName",
        "home",
        "lendablePercent",
        "reachable",
        "region",
        "site",
      ]),
      backends_ready: value.backendsReady,
      backends_total: value.backendsTotal,
      cache_isolated: value.cacheIsolated,
      certifications: value.certifications,
      country: value.country,
      display_name: value.displayName,
      home: value.home,
      lendable_percent: value.lendablePercent,
      reachable: value.reachable,
      region: value.region,
      site: value.site,
    };
  },
};
