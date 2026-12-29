// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DataDockSearchFilterOperator,
  DataDockSearchFilterOperatorSerializer,
} from "./dataDockSearchFilterOperator.js";
/**
 * A condition on one column that a result must meet, besides matching the
 * query. The column does not have to be one of `columns`.
 */
export interface DataDockSearchFilter {
  /** Name of a column of the searched table. */
  column: string;
  operator: DataDockSearchFilterOperator;
  value: string;
}

/** Converts `DataDockSearchFilter` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchFilterSerializer = {
  parse(json: any, path = "$"): DataDockSearchFilter {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["column", "operator", "value"]),
      column: decodeString(json["column"], path, "column"),
      operator: DataDockSearchFilterOperatorSerializer.parse(
        json["operator"],
        decodePath(path, "operator")
      ),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: DataDockSearchFilter): any {
    return {
      ...extraProperties(value, ["column", "operator", "value"]),
      column: value.column,
      operator: DataDockSearchFilterOperatorSerializer.serialize(value.operator),
      value: value.value,
    };
  },
};
