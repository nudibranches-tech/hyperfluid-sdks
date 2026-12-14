// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject } from "../decode.js";
/**
 * Why an instruction failed, as the route would have refused it: the status and the body, so the
 * console words it as it words any refusal.
 */
export interface InstructionRefusal {
  /** The `Problem` the route would have answered. */
  problem: { [key: string]: unknown };
  status: number;
}

/** Converts `InstructionRefusal` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionRefusalSerializer = {
  parse(json: any, path = "$"): InstructionRefusal {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["problem", "status"]),
      problem: decodeMap(json["problem"], path, "problem", (entry: any) => entry),
      status: decodeInteger(json["status"], path, "status"),
    };
  },

  serialize(value: InstructionRefusal): any {
    return {
      ...extraProperties(value, ["problem", "status"]),
      problem: value.problem,
      status: value.status,
    };
  },
};
