// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * The public read: overrides already shaped as i18next resource bundles,
 * keyed by console namespace (`signup`, `invite`, `system`) and nested exactly
 * like the shipped locale files, so the SPA merges them in without mapping
 * anything itself.
 *
 * Only overridden keys appear. An empty `bundles` is the normal answer on a
 * deployment that never customised the copy.
 */
export interface PublicSignupPageCopy {
  /** `{ "signup": { "brand": { "tagline": "…" } } }` */
  bundles: { [key: string]: unknown };
  locale: string;
}

/** Converts `PublicSignupPageCopy` values from (`parse`) and to (`serialize`) their JSON form. */
export const PublicSignupPageCopySerializer = {
  parse(json: any, path = "$"): PublicSignupPageCopy {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bundles", "locale"]),
      bundles: decodeMap(json["bundles"], path, "bundles", (entry: any) => entry),
      locale: decodeString(json["locale"], path, "locale"),
    };
  },

  serialize(value: PublicSignupPageCopy): any {
    return {
      ...extraProperties(value, ["bundles", "locale"]),
      bundles: value.bundles,
      locale: value.locale,
    };
  },
};
