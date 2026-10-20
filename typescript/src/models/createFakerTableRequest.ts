// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateFakerTableRequest {
  name: string;
  sqlRequest: string;
}

/** Converts `CreateFakerTableRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerTableRequestSerializer = {
  parse(json: any, path = "$"): CreateFakerTableRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "sql_request"]),
      name: decodeString(json["name"], path, "name"),
      sqlRequest: decodeString(json["sql_request"], path, "sql_request"),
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
