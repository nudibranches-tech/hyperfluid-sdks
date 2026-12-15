// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlanTaskStatus, PlanTaskStatusSerializer } from "./planTaskStatus.js";
import { type TaskExecutor, TaskExecutorSerializer } from "./taskExecutor.js";
/** A Task of the current Plan with who does it and where it stands. These change without editing the Plan. */
export interface PlanTask {
  executor: TaskExecutor;
  /** The row that holds the executor and the status. */
  id: string;
  key: string;
  status: PlanTaskStatus | (string & {});
}

/** Converts `PlanTask` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanTaskSerializer = {
  parse(json: any, path = "$"): PlanTask {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["executor", "id", "key", "status"]),
      executor: TaskExecutorSerializer.parse(
        json["executor"],
        decodePath(path, "executor")
      ),
      id: decodeString(json["id"], path, "id"),
      key: decodeString(json["key"], path, "key"),
      status: PlanTaskStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: PlanTask): any {
    return {
      ...extraProperties(value, ["executor", "id", "key", "status"]),
      executor: TaskExecutorSerializer.serialize(value.executor),
      id: value.id,
      key: value.key,
      status: PlanTaskStatusSerializer.serialize(value.status),
    };
  },
};
