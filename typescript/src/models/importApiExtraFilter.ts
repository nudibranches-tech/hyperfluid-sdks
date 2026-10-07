// this file is @generated
import { extraProperties } from "../json.js";
/** Filter on a field within the `extra` JSON object returned by the Import API. */
export interface ImportApiExtraFilter {
  /** Key within `extra` to filter on (e.g. "rubrique_parent_title") */
  field: string;
  /** Expected string value */
  value: string;
}

/** Converts `ImportApiExtraFilter` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportApiExtraFilterSerializer = {
  parse(json: any): ImportApiExtraFilter {
    return {
      ...extraProperties(json, ["field", "value"]),
      field: json["field"],
      value: json["value"],
    };
  },

  serialize(value: ImportApiExtraFilter): any {
    return {
      ...extraProperties(value, ["field", "value"]),
      field: value.field,
      value: value.value,
    };
  },
};
