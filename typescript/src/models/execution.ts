// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface Execution {
  attackerPerspective: string;
  instructions: string[];
  observedResult: string;
  payloads: string[];
}

/** Converts `Execution` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecutionSerializer = {
  parse(json: any, path = "$"): Execution {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attacker_perspective",
        "instructions",
        "observed_result",
        "payloads",
      ]),
      attackerPerspective: decodeString(
        json["attacker_perspective"],
        path,
        "attacker_perspective"
      ),
      instructions: decodeList(
        json["instructions"],
        path,
        "instructions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      observedResult: decodeString(json["observed_result"], path, "observed_result"),
      payloads: decodeList(
        json["payloads"],
        path,
        "payloads",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: Execution): any {
    return {
      ...extraProperties(value, [
        "attackerPerspective",
        "instructions",
        "observedResult",
        "payloads",
      ]),
      attacker_perspective: value.attackerPerspective,
      instructions: value.instructions,
      observed_result: value.observedResult,
      payloads: value.payloads,
    };
  },
};
