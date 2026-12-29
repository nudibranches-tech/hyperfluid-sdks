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
/** A field left out is left alone; a JSON `null` on a resource field clears its override. */
export interface UpdateKafkaHfServiceRequest {
  authorization?: KafkaAuthorizationModeDto | null | undefined;
  brokerReplicas?: number | null | undefined;
  consumerLagMetrics?: boolean | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  cruiseControl?: boolean | null | undefined;
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  externalAccess?: KafkaExternalAccessDto | null | undefined;
  /**
   * Switches to `grants` although principals other than the cluster's own service accounts
   * used it in the last 7 days (they lose access). Not stored.
   */
  force?: boolean | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  minInsyncReplicas?: number | null | undefined;
  replicationFactor?: number | null | undefined;
  schemaRegistryEnabled?: boolean | null | undefined;
  size?: KafkaSizePresetDto | null | undefined;
  /**
   * `true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running
   * postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a
   * node pool migration); `false` wakes it.
   */
  sleepMode?: boolean | null | undefined;
  storageSizeGb?: number | null | undefined;
  tieredStorage?: boolean | null | undefined;
}

/** Converts `UpdateKafkaHfServiceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfServiceRequestSerializer = {
  parse(json: any, path = "$"): UpdateKafkaHfServiceRequest {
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
        "force",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "replication_factor",
        "schema_registry_enabled",
        "size",
        "sleep_mode",
        "storage_size_gb",
        "tiered_storage",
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
          : json["description"],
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
      force:
        json["force"] != null
          ? decodeBoolean(json["force"], path, "force")
          : json["force"],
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
      size:
        json["size"] != null
          ? KafkaSizePresetDtoSerializer.parse(json["size"], decodePath(path, "size"))
          : json["size"],
      sleepMode:
        json["sleep_mode"] != null
          ? decodeBoolean(json["sleep_mode"], path, "sleep_mode")
          : json["sleep_mode"],
      storageSizeGb:
        json["storage_size_gb"] != null
          ? decodeInteger(json["storage_size_gb"], path, "storage_size_gb")
          : json["storage_size_gb"],
      tieredStorage:
        json["tiered_storage"] != null
          ? decodeBoolean(json["tiered_storage"], path, "tiered_storage")
          : json["tiered_storage"],
    };
  },

  serialize(value: UpdateKafkaHfServiceRequest): any {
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
        "force",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "replicationFactor",
        "schemaRegistryEnabled",
        "size",
        "sleepMode",
        "storageSizeGb",
        "tieredStorage",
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
      force: value.force,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      min_insync_replicas: value.minInsyncReplicas,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      size:
        value.size != null
          ? KafkaSizePresetDtoSerializer.serialize(value.size)
          : value.size,
      sleep_mode: value.sleepMode,
      storage_size_gb: value.storageSizeGb,
      tiered_storage: value.tieredStorage,
    };
  },
};
