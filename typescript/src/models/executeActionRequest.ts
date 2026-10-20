// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Body for `POST /ontology/action-types/{id}/execute` — the caller-supplied
 * values, keyed by parameter `api_name`. `primary_key` identifies the target
 * row and is required for `modify`/`delete` (ignored for `create`).
 */
export interface ExecuteActionRequest {
  /** `parameter api_name -> value`. Each key must name a declared parameter. */
  parameters?: { [key: string]: unknown } | undefined;
  /**
   * Primary-key value of the row to modify/delete (rendered via the PK
   * property's typed literal). Required for `modify`/`delete`.
   */
  primaryKey?: string | null | undefined;
}

/** Converts `ExecuteActionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecuteActionRequestSerializer = {
  parse(json: any, path = "$"): ExecuteActionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["parameters", "primary_key"]),
      parameters:
        json["parameters"] != null
          ? decodeMap(json["parameters"], path, "parameters", (entry: any) => entry)
          : undefined,
      primaryKey:
        json["primary_key"] != null
          ? decodeString(json["primary_key"], path, "primary_key")
          : json["primary_key"],
    };
  },

  serialize(value: ExecuteActionRequest): any {
    return {
      ...extraProperties(value, ["parameters", "primaryKey"]),
      parameters: value.parameters,
      primary_key: value.primaryKey,
    };
  },
};
