// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ExecuteFlinkSqlStatementResponse {
  operationId: string;
}

/** Converts `ExecuteFlinkSqlStatementResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecuteFlinkSqlStatementResponseSerializer = {
  parse(json: any, path = "$"): ExecuteFlinkSqlStatementResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["operation_id"]),
      operationId: decodeString(json["operation_id"], path, "operation_id"),
    };
  },

  serialize(value: ExecuteFlinkSqlStatementResponse): any {
    return {
      ...extraProperties(value, ["operationId"]),
      operation_id: value.operationId,
    };
  },
};
