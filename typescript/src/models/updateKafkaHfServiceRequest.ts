// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): UpdateKafkaHfServiceRequest {
    decodeObject(json, path);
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
      brokerReplicas:
        json["broker_replicas"] != null
          ? decodeInteger(json["broker_replicas"], path, "broker_replicas")
          : json["broker_replicas"],
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      minInsyncReplicas:
        json["min_insync_replicas"] != null
          ? decodeInteger(json["min_insync_replicas"], path, "min_insync_replicas")
          : json["min_insync_replicas"],
      replicationFactor:
        json["replication_factor"] != null
          ? decodeInteger(json["replication_factor"], path, "replication_factor")
          : json["replication_factor"],
      schemaRegistryEnabled:
        json["schema_registry_enabled"] != null
          ? decodeBoolean(
              json["schema_registry_enabled"],
              path,
              "schema_registry_enabled"
            )
          : json["schema_registry_enabled"],
      storageSizeGb:
        json["storage_size_gb"] != null
          ? decodeInteger(json["storage_size_gb"], path, "storage_size_gb")
          : json["storage_size_gb"],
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
