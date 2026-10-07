// this file is @generated
import { extraProperties } from "../json.js";

export interface QueryResultColumn {
  dataType: string;
  name: string;
}

/** Converts `QueryResultColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryResultColumnSerializer = {
  parse(json: any): QueryResultColumn {
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: json["data_type"],
      name: json["name"],
    };
  },

  serialize(value: QueryResultColumn): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: value.dataType,
      name: value.name,
    };
  },
};
