// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A dashboard-level filter (issue #2948). Its value is substituted into
 * widget SQL wherever `{{name}}` appears; substitution happens client-side
 * with typed escaping, and Bifrost's SELECT-only validator is the security
 * backstop (a value that tries to inject non-SELECT is rejected at execution).
 */
export interface DashboardVariable {
  /** Default value (string form; date_range is "start,end"). */
  default?: string | null | undefined;
  /** Human label for the filter bar. */
  label?: string | null | undefined;
  /** Placeholder name; `{{name}}` in widget SQL is replaced by the value. */
  name: string;
  /** For `select`: a SELECT returning one column of options. */
  optionsSql?: string | null | undefined;
  /** "text" | "number" | "date" | "date_range" | "select". */
  varType: string;
}

/** Converts `DashboardVariable` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardVariableSerializer = {
  parse(json: any, path = "$"): DashboardVariable {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default", "label", "name", "options_sql", "var_type"]),
      default:
        json["default"] != null
          ? decodeString(json["default"], path, "default")
          : json["default"],
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      name: decodeString(json["name"], path, "name"),
      optionsSql:
        json["options_sql"] != null
          ? decodeString(json["options_sql"], path, "options_sql")
          : json["options_sql"],
      varType: decodeString(json["var_type"], path, "var_type"),
    };
  },

  serialize(value: DashboardVariable): any {
    return {
      ...extraProperties(value, ["default", "label", "name", "optionsSql", "varType"]),
      default: value.default,
      label: value.label,
      name: value.name,
      options_sql: value.optionsSql,
      var_type: value.varType,
    };
  },
};
