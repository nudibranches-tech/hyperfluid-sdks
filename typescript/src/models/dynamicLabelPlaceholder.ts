// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Placeholder definition for dynamic labels.
 * Used to extract variable parts from documents (dates, names, etc.)
 */
export interface DynamicLabelPlaceholder {
  /** Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules") */
  format: string;
  /** Unique identifier for this placeholder (e.g., "year", "employee_name") */
  id: string;
  /** Validation rules for the extracted value */
  rules?: string[] | undefined;
  /** Instructions for the LLM on how to extract this value from the document */
  source: string;
}

/** Converts `DynamicLabelPlaceholder` values from (`parse`) and to (`serialize`) their JSON form. */
export const DynamicLabelPlaceholderSerializer = {
  parse(json: any, path = "$"): DynamicLabelPlaceholder {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["format", "id", "rules", "source"]),
      format: decodeString(json["format"], path, "format"),
      id: decodeString(json["id"], path, "id"),
      rules:
        json["rules"] != null
          ? decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      source: decodeString(json["source"], path, "source"),
    };
  },

  serialize(value: DynamicLabelPlaceholder): any {
    return {
      ...extraProperties(value, ["format", "id", "rules", "source"]),
      format: value.format,
      id: value.id,
      rules: value.rules,
      source: value.source,
    };
  },
};
