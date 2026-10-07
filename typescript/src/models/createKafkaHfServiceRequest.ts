// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateKafkaHfServiceRequest {
  brokerReplicas?: number | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  description?: string | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  minInsyncReplicas?: number | undefined;
  name: string;
  replicationFactor?: number | undefined;
  schemaRegistryEnabled?: boolean | undefined;
  storageSizeGb?: number | undefined;
}

/** Converts `CreateKafkaHfServiceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfServiceRequestSerializer = {
  parse(json: any): CreateKafkaHfServiceRequest {
    return {
      ...extraProperties(json, [
        "broker_replicas",
        "cpu_limit",
        "cpu_request",
        "description",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "name",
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
      name: json["name"],
      replicationFactor: json["replication_factor"],
      schemaRegistryEnabled: json["schema_registry_enabled"],
      storageSizeGb: json["storage_size_gb"],
    };
  },

  serialize(value: CreateKafkaHfServiceRequest): any {
    return {
      ...extraProperties(value, [
        "brokerReplicas",
        "cpuLimit",
        "cpuRequest",
        "description",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "name",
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
      name: value.name,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      storage_size_gb: value.storageSizeGb,
    };
  },
};
