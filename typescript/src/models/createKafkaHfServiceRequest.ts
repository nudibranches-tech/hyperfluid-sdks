// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type KafkaAuthorizationModeDto,
  KafkaAuthorizationModeDtoSerializer,
} from "./kafkaAuthorizationModeDto.js";
import {
  type KafkaExternalAccessDto,
  KafkaExternalAccessDtoSerializer,
} from "./kafkaExternalAccessDto.js";
import {
  type KafkaSizePresetDto,
  KafkaSizePresetDtoSerializer,
} from "./kafkaSizePresetDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/**
 * Every sizing field is optional: when one is absent, the platform applies the `size` preset, or
 * its default without a preset.
 */
export interface CreateKafkaHfServiceRequest {
  authorization?: KafkaAuthorizationModeDto | null | undefined;
  brokerReplicas?: number | null | undefined;
  /** Deploys the Kafka Exporter for consumer-group lag. */
  consumerLagMetrics?: boolean | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  cruiseControl?: boolean | null | undefined;
  description?: string | undefined;
  egress?: WorkloadEgress | null | undefined;
  externalAccess?: KafkaExternalAccessDto | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  minInsyncReplicas?: number | null | undefined;
  name: string;
  replicationFactor?: number | null | undefined;
  schemaRegistryEnabled?: boolean | null | undefined;
  size?: KafkaSizePresetDto | null | undefined;
  storageSizeGb?: number | null | undefined;
  tieredStorage?: boolean | null | undefined;
  /**
   * Volume backend (a `VolumeBackend` id, from `GET
   * /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the
   * platform chooses the default. `403` when the backend is not granted to the environment,
   * `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `CreateKafkaHfServiceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfServiceRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfServiceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "authorization",
        "broker_replicas",
        "consumer_lag_metrics",
        "cpu_limit",
        "cpu_request",
        "cruise_control",
        "description",
        "egress",
        "external_access",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "name",
        "replication_factor",
        "schema_registry_enabled",
        "size",
        "storage_size_gb",
        "tiered_storage",
        "volume_backend",
      ]),
      authorization:
        json["authorization"] != null
          ? KafkaAuthorizationModeDtoSerializer.parse(
              json["authorization"],
              decodePath(path, "authorization")
            )
          : json["authorization"],
      brokerReplicas:
        json["broker_replicas"] != null
          ? decodeInteger(json["broker_replicas"], path, "broker_replicas")
          : json["broker_replicas"],
      consumerLagMetrics:
        json["consumer_lag_metrics"] != null
          ? decodeBoolean(json["consumer_lag_metrics"], path, "consumer_lag_metrics")
          : json["consumer_lag_metrics"],
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      cruiseControl:
        json["cruise_control"] != null
          ? decodeBoolean(json["cruise_control"], path, "cruise_control")
          : json["cruise_control"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : undefined,
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      externalAccess:
        json["external_access"] != null
          ? KafkaExternalAccessDtoSerializer.parse(
              json["external_access"],
              decodePath(path, "external_access")
            )
          : json["external_access"],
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
      name: decodeString(json["name"], path, "name"),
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
      size:
        json["size"] != null
          ? KafkaSizePresetDtoSerializer.parse(json["size"], decodePath(path, "size"))
          : json["size"],
      storageSizeGb:
        json["storage_size_gb"] != null
          ? decodeInteger(json["storage_size_gb"], path, "storage_size_gb")
          : json["storage_size_gb"],
      tieredStorage:
        json["tiered_storage"] != null
          ? decodeBoolean(json["tiered_storage"], path, "tiered_storage")
          : json["tiered_storage"],
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: CreateKafkaHfServiceRequest): any {
    return {
      ...extraProperties(value, [
        "authorization",
        "brokerReplicas",
        "consumerLagMetrics",
        "cpuLimit",
        "cpuRequest",
        "cruiseControl",
        "description",
        "egress",
        "externalAccess",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "name",
        "replicationFactor",
        "schemaRegistryEnabled",
        "size",
        "storageSizeGb",
        "tieredStorage",
        "volumeBackend",
      ]),
      authorization:
        value.authorization != null
          ? KafkaAuthorizationModeDtoSerializer.serialize(value.authorization)
          : value.authorization,
      broker_replicas: value.brokerReplicas,
      consumer_lag_metrics: value.consumerLagMetrics,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      cruise_control: value.cruiseControl,
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      external_access:
        value.externalAccess != null
          ? KafkaExternalAccessDtoSerializer.serialize(value.externalAccess)
          : value.externalAccess,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      min_insync_replicas: value.minInsyncReplicas,
      name: value.name,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      size:
        value.size != null
          ? KafkaSizePresetDtoSerializer.serialize(value.size)
          : value.size,
      storage_size_gb: value.storageSizeGb,
      tiered_storage: value.tieredStorage,
      volume_backend: value.volumeBackend,
    };
  },
};
