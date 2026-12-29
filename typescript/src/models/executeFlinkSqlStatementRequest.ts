// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ExecuteFlinkSqlStatementRequest {
  /** One SQL statement, at most 64 KiB. */
  statement: string;
}

/** Converts `ExecuteFlinkSqlStatementRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecuteFlinkSqlStatementRequestSerializer = {
  parse(json: any, path = "$"): ExecuteFlinkSqlStatementRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["statement"]),
      statement: decodeString(json["statement"], path, "statement"),
    };
  },

  serialize(value: ExecuteFlinkSqlStatementRequest): any {
    return {
      ...extraProperties(value, ["statement"]),
      statement: value.statement,
    };
  },
};
