// this file is @generated
import { extraProperties } from "../json.js";
/**
 * The live `Dagster` CRD spec (source of truth in K8s), including fields the DB
 * does not cache (sleep_mode).
 */
export interface DagsterCrdSpecResponse {
  codeLocationImage?: string | null | undefined;
  computeLogBucket?: string | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  postgresRef?: string | null | undefined;
  sleepMode: boolean;
  webserverReplicas: number;
}

/** Converts `DagsterCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DagsterCrdSpecResponseSerializer = {
  parse(json: any): DagsterCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "code_location_image",
        "compute_log_bucket",
        "cpu_limit",
        "cpu_request",
        "memory_limit",
        "memory_request",
        "postgres_ref",
        "sleep_mode",
        "webserver_replicas",
      ]),
      codeLocationImage: json["code_location_image"],
      computeLogBucket: json["compute_log_bucket"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      postgresRef: json["postgres_ref"],
      sleepMode: json["sleep_mode"],
      webserverReplicas: json["webserver_replicas"],
    };
  },

  serialize(value: DagsterCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "codeLocationImage",
        "computeLogBucket",
        "cpuLimit",
        "cpuRequest",
        "memoryLimit",
        "memoryRequest",
        "postgresRef",
        "sleepMode",
        "webserverReplicas",
      ]),
      code_location_image: value.codeLocationImage,
      compute_log_bucket: value.computeLogBucket,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      postgres_ref: value.postgresRef,
      sleep_mode: value.sleepMode,
      webserver_replicas: value.webserverReplicas,
    };
  },
};
