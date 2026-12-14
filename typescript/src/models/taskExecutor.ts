// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExecutorKind, ExecutorKindSerializer } from "./executorKind.js";
/** Who does a Task: the AI, or a named person. */
export interface TaskExecutor {
  kind: ExecutorKind;
  userId?: string | null | undefined;
}

/** Converts `TaskExecutor` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaskExecutorSerializer = {
  parse(json: any, path = "$"): TaskExecutor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "user_id"]),
      kind: ExecutorKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      userId:
        json["user_id"] != null
          ? decodeString(json["user_id"], path, "user_id")
          : json["user_id"],
    };
  },

  serialize(value: TaskExecutor): any {
    return {
      ...extraProperties(value, ["kind", "userId"]),
      kind: ExecutorKindSerializer.serialize(value.kind),
      user_id: value.userId,
    };
  },
};
