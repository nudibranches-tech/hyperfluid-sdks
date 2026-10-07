// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): DynamicLabel {
    return {
      ...extraProperties(json, ["format", "placeholders"]),
      format: json["format"],
      placeholders: json["placeholders"].map((item: any) =>
        DynamicLabelPlaceholderSerializer.parse(item)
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
