// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DynamicLabelPlaceholder,
  DynamicLabelPlaceholderSerializer,
} from "./dynamicLabelPlaceholder.js";
/**
 * Dynamic label configuration with format string and placeholders.
 * The format string contains placeholders like {year}, {date}, {name} that
 * get replaced with extracted values.
 */
export interface DynamicLabel {
  /** Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}") */
  format: string;
  /** Placeholders to extract from the document */
  placeholders: DynamicLabelPlaceholder[];
}

/** Converts `DynamicLabel` values from (`parse`) and to (`serialize`) their JSON form. */
export const DynamicLabelSerializer = {
  parse(json: any, path = "$"): DynamicLabel {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["format", "placeholders"]),
      format: decodeString(json["format"], path, "format"),
      placeholders: decodeList(
        json["placeholders"],
        path,
        "placeholders",
        (item: any, p: string, i: number) =>
          DynamicLabelPlaceholderSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: DynamicLabel): any {
    return {
      ...extraProperties(value, ["format", "placeholders"]),
      format: value.format,
      placeholders: value.placeholders.map((item: any) =>
        DynamicLabelPlaceholderSerializer.serialize(item)
      ),
    };
  },
};
