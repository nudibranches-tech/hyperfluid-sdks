// this file is @generated
import { extraProperties } from "../json.js";

export interface UpdateKafkaHfServiceRequest {
  brokerReplicas?: number | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  description?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  minInsyncReplicas?: number | null | undefined;
  replicationFactor?: number | null | undefined;
  schemaRegistryEnabled?: boolean | null | undefined;
  storageSizeGb?: number | null | undefined;
}

/** Converts `UpdateKafkaHfServiceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfServiceRequestSerializer = {
  parse(json: any): UpdateKafkaHfServiceRequest {
    return {
      ...extraProperties(json, [
        "broker_replicas",
        "cpu_limit",
        "cpu_request",
        "description",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "replication_factor",
        "schema_registry_enabled",
        "storage_size_gb",
      ]),
      brokerReplicas: json["broker_replicas"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      description: json["description"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      minInsyncReplicas: json["min_insync_replicas"],
      replicationFactor: json["replication_factor"],
      schemaRegistryEnabled: json["schema_registry_enabled"],
      storageSizeGb: json["storage_size_gb"],
    };
  },

  serialize(value: UpdateKafkaHfServiceRequest): any {
    return {
      ...extraProperties(value, [
        "brokerReplicas",
        "cpuLimit",
        "cpuRequest",
        "description",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "replicationFactor",
        "schemaRegistryEnabled",
        "storageSizeGb",
      ]),
      broker_replicas: value.brokerReplicas,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      description: value.description,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      min_insync_replicas: value.minInsyncReplicas,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      storage_size_gb: value.storageSizeGb,
    };
  },
};
