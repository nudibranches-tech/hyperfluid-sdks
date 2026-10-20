// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** FileSorter routing configuration */
export interface FileSorterRoutingConfig {
  /** Default category if no label matches */
  defaultCategory?: string | null | undefined;
  /** Regex to extract prefix from source path (single capture group) */
  sourcePrefixRegex?: string | null | undefined;
}

/** Converts `FileSorterRoutingConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterRoutingConfigSerializer = {
  parse(json: any, path = "$"): FileSorterRoutingConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default_category", "source_prefix_regex"]),
      defaultCategory:
        json["default_category"] != null
          ? decodeString(json["default_category"], path, "default_category")
          : json["default_category"],
      sourcePrefixRegex:
        json["source_prefix_regex"] != null
          ? decodeString(json["source_prefix_regex"], path, "source_prefix_regex")
          : json["source_prefix_regex"],
    };
  },

  serialize(value: FileSorterRoutingConfig): any {
    return {
      ...extraProperties(value, ["defaultCategory", "sourcePrefixRegex"]),
      default_category: value.defaultCategory,
      source_prefix_regex: value.sourcePrefixRegex,
    };
  },
};
