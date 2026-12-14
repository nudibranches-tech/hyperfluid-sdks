// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type PlanTaskStatus, PlanTaskStatusSerializer } from "./planTaskStatus.js";
import { type TaskExecutor, TaskExecutorSerializer } from "./taskExecutor.js";
/** Reassigns or moves a Task: not an edit of the Plan, so no approval is voided. */
export interface UpdateTaskRequest {
  executor?: TaskExecutor | null | undefined;
  status?: PlanTaskStatus | null | undefined;
}

/** Converts `UpdateTaskRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateTaskRequestSerializer = {
  parse(json: any, path = "$"): UpdateTaskRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["executor", "status"]),
      executor:
        json["executor"] != null
          ? TaskExecutorSerializer.parse(json["executor"], decodePath(path, "executor"))
          : json["executor"],
      status:
        json["status"] != null
          ? PlanTaskStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
    };
  },

  serialize(value: UpdateTaskRequest): any {
    return {
      ...extraProperties(value, ["executor", "status"]),
      executor:
        value.executor != null
          ? TaskExecutorSerializer.serialize(value.executor)
          : value.executor,
      status:
        value.status != null
          ? PlanTaskStatusSerializer.serialize(value.status)
          : value.status,
    };
  },
};
