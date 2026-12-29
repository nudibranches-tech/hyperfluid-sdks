// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** CPU and memory of one pod, as Kubernetes quantities (`500m`, `2`, `2048Mi`, `4Gi`). */
export interface FlinkResourcesDto {
  cpu: string;
  memory: string;
}

/** Converts `FlinkResourcesDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkResourcesDtoSerializer = {
  parse(json: any, path = "$"): FlinkResourcesDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "memory"]),
      cpu: decodeString(json["cpu"], path, "cpu"),
      memory: decodeString(json["memory"], path, "memory"),
    };
  },

  serialize(value: FlinkResourcesDto): any {
    return {
      ...extraProperties(value, ["cpu", "memory"]),
      cpu: value.cpu,
      memory: value.memory,
    };
  },
};
