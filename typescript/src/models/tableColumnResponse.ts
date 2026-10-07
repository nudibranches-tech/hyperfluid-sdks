// this file is @generated
import { extraProperties } from "../json.js";

export interface TableColumnResponse {
  dataType: string;
  name: string;
}

/** Converts `TableColumnResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableColumnResponseSerializer = {
  parse(json: any): TableColumnResponse {
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: json["data_type"],
      name: json["name"],
    };
  },

  serialize(value: TableColumnResponse): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: value.dataType,
      name: value.name,
    };
  },
};
