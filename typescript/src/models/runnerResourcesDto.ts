// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * What a flavor resolves to on the pod, as the operator renders it —
 * request = limit on each container, and the data-root PVC size.
 */
export interface RunnerResourcesDto {
  dindCpu: string;
  dindMemory: string;
  /** Docker data root (the Block-mode OCI store PVC). */
  disk: string;
  runnerCpu: string;
  runnerMemory: string;
}

/** Converts `RunnerResourcesDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerResourcesDtoSerializer = {
  parse(json: any, path = "$"): RunnerResourcesDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "dind_cpu",
        "dind_memory",
        "disk",
        "runner_cpu",
        "runner_memory",
      ]),
      dindCpu: decodeString(json["dind_cpu"], path, "dind_cpu"),
      dindMemory: decodeString(json["dind_memory"], path, "dind_memory"),
      disk: decodeString(json["disk"], path, "disk"),
      runnerCpu: decodeString(json["runner_cpu"], path, "runner_cpu"),
      runnerMemory: decodeString(json["runner_memory"], path, "runner_memory"),
    };
  },

  serialize(value: RunnerResourcesDto): any {
    return {
      ...extraProperties(value, [
        "dindCpu",
        "dindMemory",
        "disk",
        "runnerCpu",
        "runnerMemory",
      ]),
      dind_cpu: value.dindCpu,
      dind_memory: value.dindMemory,
      disk: value.disk,
      runner_cpu: value.runnerCpu,
      runner_memory: value.runnerMemory,
    };
  },
};
