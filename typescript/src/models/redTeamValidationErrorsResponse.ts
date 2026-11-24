// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type StoredValidationError,
  StoredValidationErrorSerializer,
} from "./storedValidationError.js";

export interface RedTeamValidationErrorsResponse {
  errors: StoredValidationError[];
  runId: string;
  /** Every violation the bundle had; `errors` keeps the first twenty. */
  total: number;
}

/** Converts `RedTeamValidationErrorsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamValidationErrorsResponseSerializer = {
  parse(json: any, path = "$"): RedTeamValidationErrorsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["errors", "run_id", "total"]),
      errors: decodeList(
        json["errors"],
        path,
        "errors",
        (item: any, p: string, i: number) =>
          StoredValidationErrorSerializer.parse(item, decodePath(p, i))
      ),
      runId: decodeString(json["run_id"], path, "run_id"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: RedTeamValidationErrorsResponse): any {
    return {
      ...extraProperties(value, ["errors", "runId", "total"]),
      errors: value.errors.map((item: any) =>
        StoredValidationErrorSerializer.serialize(item)
      ),
      run_id: value.runId,
      total: value.total,
    };
  },
};
