// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface FlinkTaskManagerDto {
  cpu: string;
  memory: string;
  replicas?: number | null | undefined;
  taskSlots?: number | null | undefined;
}

/** Converts `FlinkTaskManagerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkTaskManagerDtoSerializer = {
  parse(json: any, path = "$"): FlinkTaskManagerDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "memory", "replicas", "task_slots"]),
      cpu: decodeString(json["cpu"], path, "cpu"),
      memory: decodeString(json["memory"], path, "memory"),
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      taskSlots:
        json["task_slots"] != null
          ? decodeInteger(json["task_slots"], path, "task_slots")
          : json["task_slots"],
    };
  },

  serialize(value: FlinkTaskManagerDto): any {
    return {
      ...extraProperties(value, ["cpu", "memory", "replicas", "taskSlots"]),
      cpu: value.cpu,
      memory: value.memory,
      replicas: value.replicas,
      task_slots: value.taskSlots,
    };
  },
};
