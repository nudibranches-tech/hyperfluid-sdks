// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A SQL script, at most 64 KiB, run by the platform's SQL runner. */
export interface FlinkSqlDto {
  script: string;
}

/** Converts `FlinkSqlDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSqlDtoSerializer = {
  parse(json: any, path = "$"): FlinkSqlDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["script"]),
      script: decodeString(json["script"], path, "script"),
    };
  },

  serialize(value: FlinkSqlDto): any {
    return {
      ...extraProperties(value, ["script"]),
      script: value.script,
    };
  },
};
