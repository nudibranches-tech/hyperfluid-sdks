// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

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
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers'
   * volumes sit on. Absent, the platform resolves the default when the
   * cluster is reconciled and nothing is stored in the KafkaHFService spec.
   * `403` when the backend is not granted to the environment, `422` when it
   * is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `CreateKafkaHfServiceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfServiceRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfServiceRequest {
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
        "name",
        "replication_factor",
        "schema_registry_enabled",
        "storage_size_gb",
        "volume_backend",
      ]),
      brokerReplicas:
        json["broker_replicas"] != null
          ? decodeInteger(json["broker_replicas"], path, "broker_replicas")
          : undefined,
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
          : undefined,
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
          : undefined,
      name: decodeString(json["name"], path, "name"),
      replicationFactor:
        json["replication_factor"] != null
          ? decodeInteger(json["replication_factor"], path, "replication_factor")
          : undefined,
      schemaRegistryEnabled:
        json["schema_registry_enabled"] != null
          ? decodeBoolean(
              json["schema_registry_enabled"],
              path,
              "schema_registry_enabled"
            )
          : undefined,
      storageSizeGb:
        json["storage_size_gb"] != null
          ? decodeInteger(json["storage_size_gb"], path, "storage_size_gb")
          : undefined,
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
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
        "volumeBackend",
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
      volume_backend: value.volumeBackend,
    };
  },
};
