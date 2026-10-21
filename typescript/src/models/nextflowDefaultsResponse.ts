// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Platform defaults an absent environment/run field resolves to at reconcile
 * (ADR-0050 §5) - read straight off `hf_lib_domain_nextflow`'s constants, so
 * this is the single source of truth the frontend's placeholders follow
 * instead of a hand-copied TypeScript duplicate that can drift.
 */
export interface NextflowDefaultsResponse {
  /** Default head CPU (request and limit). */
  headCpu: string;
  /** Default head memory (request and limit). */
  headMemory: string;
  /** Ceiling on `spec.buckets`. */
  maxBuckets: number;
  /** Largest accepted environment `config` text, in bytes. */
  maxConfigBytes: number;
  /** Largest accepted `params` document, in bytes. */
  maxParamsBytes: number;
  /** Longest accepted run name. */
  maxRunNameLen: number;
  /** Nextflow release the platform runtime image is built on. */
  nextflowVersion: string;
  /** Default head wall-clock ceiling of a run, in minutes. */
  runTimeoutMinutes: number;
  /** Default total CPU of the task namespace. */
  taskCpu: string;
  /** Default `count/pods` ceiling of the task namespace. */
  taskMaxPods: number;
  /** Default total memory of the task namespace. */
  taskMemory: string;
  /** Default size of the shared work volume (a Kubernetes quantity). */
  workVolumeSize: string;
}

/** Converts `NextflowDefaultsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowDefaultsResponseSerializer = {
  parse(json: any, path = "$"): NextflowDefaultsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "head_cpu",
        "head_memory",
        "max_buckets",
        "max_config_bytes",
        "max_params_bytes",
        "max_run_name_len",
        "nextflow_version",
        "run_timeout_minutes",
        "task_cpu",
        "task_max_pods",
        "task_memory",
        "work_volume_size",
      ]),
      headCpu: decodeString(json["head_cpu"], path, "head_cpu"),
      headMemory: decodeString(json["head_memory"], path, "head_memory"),
      maxBuckets: decodeInteger(json["max_buckets"], path, "max_buckets"),
      maxConfigBytes: decodeInteger(json["max_config_bytes"], path, "max_config_bytes"),
      maxParamsBytes: decodeInteger(json["max_params_bytes"], path, "max_params_bytes"),
      maxRunNameLen: decodeInteger(json["max_run_name_len"], path, "max_run_name_len"),
      nextflowVersion: decodeString(json["nextflow_version"], path, "nextflow_version"),
      runTimeoutMinutes: decodeInteger(
        json["run_timeout_minutes"],
        path,
        "run_timeout_minutes"
      ),
      taskCpu: decodeString(json["task_cpu"], path, "task_cpu"),
      taskMaxPods: decodeInteger(json["task_max_pods"], path, "task_max_pods"),
      taskMemory: decodeString(json["task_memory"], path, "task_memory"),
      workVolumeSize: decodeString(json["work_volume_size"], path, "work_volume_size"),
    };
  },

  serialize(value: NextflowDefaultsResponse): any {
    return {
      ...extraProperties(value, [
        "headCpu",
        "headMemory",
        "maxBuckets",
        "maxConfigBytes",
        "maxParamsBytes",
        "maxRunNameLen",
        "nextflowVersion",
        "runTimeoutMinutes",
        "taskCpu",
        "taskMaxPods",
        "taskMemory",
        "workVolumeSize",
      ]),
      head_cpu: value.headCpu,
      head_memory: value.headMemory,
      max_buckets: value.maxBuckets,
      max_config_bytes: value.maxConfigBytes,
      max_params_bytes: value.maxParamsBytes,
      max_run_name_len: value.maxRunNameLen,
      nextflow_version: value.nextflowVersion,
      run_timeout_minutes: value.runTimeoutMinutes,
      task_cpu: value.taskCpu,
      task_max_pods: value.taskMaxPods,
      task_memory: value.taskMemory,
      work_volume_size: value.workVolumeSize,
    };
  },
};
