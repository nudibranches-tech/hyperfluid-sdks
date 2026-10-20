// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkerAutoScaling,
  WorkerAutoScalingSerializer,
} from "./workerAutoScaling.js";

export interface TrinoInternalConfig {
  coordinatorCpu?: string | null | undefined;
  coordinatorMemory?: string | null | undefined;
  hashPartitionCount?: number | null | undefined;
  maxMemoryPerNode?: string | null | undefined;
  queryMaxExecutionTime?: string | null | undefined;
  queryMaxMemory?: string | null | undefined;
  taskConcurrency?: number | null | undefined;
  workerAutoScaling?: WorkerAutoScaling | null | undefined;
  workerCpu?: string | null | undefined;
  workerMemory?: string | null | undefined;
  workerReplicas: number;
}

/** Converts `TrinoInternalConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoInternalConfigSerializer = {
  parse(json: any, path = "$"): TrinoInternalConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "coordinator_cpu",
        "coordinator_memory",
        "hash_partition_count",
        "max_memory_per_node",
        "query_max_execution_time",
        "query_max_memory",
        "task_concurrency",
        "worker_auto_scaling",
        "worker_cpu",
        "worker_memory",
        "worker_replicas",
      ]),
      coordinatorCpu:
        json["coordinator_cpu"] != null
          ? decodeString(json["coordinator_cpu"], path, "coordinator_cpu")
          : json["coordinator_cpu"],
      coordinatorMemory:
        json["coordinator_memory"] != null
          ? decodeString(json["coordinator_memory"], path, "coordinator_memory")
          : json["coordinator_memory"],
      hashPartitionCount:
        json["hash_partition_count"] != null
          ? decodeInteger(json["hash_partition_count"], path, "hash_partition_count")
          : json["hash_partition_count"],
      maxMemoryPerNode:
        json["max_memory_per_node"] != null
          ? decodeString(json["max_memory_per_node"], path, "max_memory_per_node")
          : json["max_memory_per_node"],
      queryMaxExecutionTime:
        json["query_max_execution_time"] != null
          ? decodeString(
              json["query_max_execution_time"],
              path,
              "query_max_execution_time"
            )
          : json["query_max_execution_time"],
      queryMaxMemory:
        json["query_max_memory"] != null
          ? decodeString(json["query_max_memory"], path, "query_max_memory")
          : json["query_max_memory"],
      taskConcurrency:
        json["task_concurrency"] != null
          ? decodeInteger(json["task_concurrency"], path, "task_concurrency")
          : json["task_concurrency"],
      workerAutoScaling:
        json["worker_auto_scaling"] != null
          ? WorkerAutoScalingSerializer.parse(
              json["worker_auto_scaling"],
              decodePath(path, "worker_auto_scaling")
            )
          : json["worker_auto_scaling"],
      workerCpu:
        json["worker_cpu"] != null
          ? decodeString(json["worker_cpu"], path, "worker_cpu")
          : json["worker_cpu"],
      workerMemory:
        json["worker_memory"] != null
          ? decodeString(json["worker_memory"], path, "worker_memory")
          : json["worker_memory"],
      workerReplicas: decodeInteger(json["worker_replicas"], path, "worker_replicas"),
    };
  },

  serialize(value: TrinoInternalConfig): any {
    return {
      ...extraProperties(value, [
        "coordinatorCpu",
        "coordinatorMemory",
        "hashPartitionCount",
        "maxMemoryPerNode",
        "queryMaxExecutionTime",
        "queryMaxMemory",
        "taskConcurrency",
        "workerAutoScaling",
        "workerCpu",
        "workerMemory",
        "workerReplicas",
      ]),
      coordinator_cpu: value.coordinatorCpu,
      coordinator_memory: value.coordinatorMemory,
      hash_partition_count: value.hashPartitionCount,
      max_memory_per_node: value.maxMemoryPerNode,
      query_max_execution_time: value.queryMaxExecutionTime,
      query_max_memory: value.queryMaxMemory,
      task_concurrency: value.taskConcurrency,
      worker_auto_scaling:
        value.workerAutoScaling != null
          ? WorkerAutoScalingSerializer.serialize(value.workerAutoScaling)
          : value.workerAutoScaling,
      worker_cpu: value.workerCpu,
      worker_memory: value.workerMemory,
      worker_replicas: value.workerReplicas,
    };
  },
};
