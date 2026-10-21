// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Why a run failed: the status and message `POST /api/v1/tiny-query/execute`
 * would have answered with.
 */
export interface QueryRunError {
  message: string;
  status: number;
}

/** Converts `QueryRunError` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryRunErrorSerializer = {
  parse(json: any, path = "$"): QueryRunError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "status"]),
      message: decodeString(json["message"], path, "message"),
      status: decodeInteger(json["status"], path, "status"),
    };
  },

  serialize(value: QueryRunError): any {
    return {
      ...extraProperties(value, ["message", "status"]),
      message: value.message,
      status: value.status,
    };
  },
};
