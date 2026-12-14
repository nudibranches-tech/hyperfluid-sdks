// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Runs the AI Tasks of the Change's Plan. */
export interface BuildRequest {
  /** A note for the Builder, the last paragraph of its prompt. */
  note?: string | null | undefined;
  /** Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run). */
  taskKeys?: string[] | null | undefined;
}

/** Converts `BuildRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildRequestSerializer = {
  parse(json: any, path = "$"): BuildRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note", "task_keys"]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      taskKeys:
        json["task_keys"] != null
          ? decodeList(
              json["task_keys"],
              path,
              "task_keys",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["task_keys"],
    };
  },

  serialize(value: BuildRequest): any {
    return {
      ...extraProperties(value, ["note", "taskKeys"]),
      note: value.note,
      task_keys: value.taskKeys,
    };
  },
};
