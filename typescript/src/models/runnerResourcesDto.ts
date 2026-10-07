// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): RunnerResourcesDto {
    return {
      ...extraProperties(json, [
        "dind_cpu",
        "dind_memory",
        "disk",
        "runner_cpu",
        "runner_memory",
      ]),
      dindCpu: json["dind_cpu"],
      dindMemory: json["dind_memory"],
      disk: json["disk"],
      runnerCpu: json["runner_cpu"],
      runnerMemory: json["runner_memory"],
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
