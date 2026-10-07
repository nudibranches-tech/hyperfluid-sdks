// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateFakerTableRequest {
  name: string;
  sqlRequest: string;
}

/** Converts `CreateFakerTableRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerTableRequestSerializer = {
  parse(json: any): CreateFakerTableRequest {
    return {
      ...extraProperties(json, ["name", "sql_request"]),
      name: json["name"],
      sqlRequest: json["sql_request"],
    };
  },

  serialize(value: CreateFakerTableRequest): any {
    return {
      ...extraProperties(value, ["name", "sqlRequest"]),
      name: value.name,
      sql_request: value.sqlRequest,
    };
  },
};
