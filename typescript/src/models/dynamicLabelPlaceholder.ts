// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): DynamicLabelPlaceholder {
    return {
      ...extraProperties(json, ["format", "id", "rules", "source"]),
      format: json["format"],
      id: json["id"],
      rules: json["rules"],
      source: json["source"],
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
