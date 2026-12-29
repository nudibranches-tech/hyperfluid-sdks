// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface DeployFlinkSqlJobRequest {
  /** The new deployment's name (same rules as a deployment's). */
  name: string;
  parallelism: number;
  /** One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`. */
  statement: string;
}

/** Converts `DeployFlinkSqlJobRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeployFlinkSqlJobRequestSerializer = {
  parse(json: any, path = "$"): DeployFlinkSqlJobRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "parallelism", "statement"]),
      name: decodeString(json["name"], path, "name"),
      parallelism: decodeInteger(json["parallelism"], path, "parallelism"),
      statement: decodeString(json["statement"], path, "statement"),
    };
  },

  serialize(value: DeployFlinkSqlJobRequest): any {
    return {
      ...extraProperties(value, ["name", "parallelism", "statement"]),
      name: value.name,
      parallelism: value.parallelism,
      statement: value.statement,
    };
  },
};
