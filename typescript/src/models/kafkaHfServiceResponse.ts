// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";
import {
  type KafkaAuthorizationModeDto,
  KafkaAuthorizationModeDtoSerializer,
} from "./kafkaAuthorizationModeDto.js";
import {
  type KafkaExternalAccessModeDto,
  KafkaExternalAccessModeDtoSerializer,
} from "./kafkaExternalAccessModeDto.js";
import {
  type KafkaExternalListenerDto,
  KafkaExternalListenerDtoSerializer,
} from "./kafkaExternalListenerDto.js";
import {
  type KafkaNodePoolMigrationResponse,
  KafkaNodePoolMigrationResponseSerializer,
} from "./kafkaNodePoolMigrationResponse.js";
import {
  type KafkaSizePresetDto,
  KafkaSizePresetDtoSerializer,
} from "./kafkaSizePresetDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface KafkaHfServiceResponse {
  authorization: KafkaAuthorizationModeDto | (string & {});
  bootstrapServers?: string | null | undefined;
  /**
   * The broker count the platform resolves for the cluster (the request's value, else the
   * `size` preset's, else the legacy one).
   */
  brokerReplicas: number;
  /**
   * The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it denies
   * everything. Filled on the detail `GET` only; `false` on lists.
   */
  bundleStale?: boolean | undefined;
  /**
   * Whether the cluster CA certificate is published (`GET .../cluster-ca` answers 200).
   * Filled on the detail `GET` only; `false` on lists.
   */
  clusterCaAvailable?: boolean | undefined;
  consumerLagMetrics?: boolean | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  createdAt: Date;
  cruiseControl?: boolean | null | undefined;
  description: string;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  /**
   * The sizing fields the cluster sets explicitly, on top of `size` (or without one): any of
   * `broker_replicas`, `storage_size_gb`, `replication_factor`, `min_insync_replicas`,
   * `cpu_request`, `cpu_limit`, `memory_request`, `memory_limit`. An override wins over the
   * preset, so a cluster with `size` and a non-empty list is not the preset's size: the
   * console shows it as custom. Choosing a preset clears them.
   */
  explicitSizing?: string[] | undefined;
  externalAccessMode?: (KafkaExternalAccessModeDto | (string & {})) | null | undefined;
  externalBootstrapServers?: string | null | undefined;
  externalListener?: (KafkaExternalListenerDto | (string & {})) | null | undefined;
  harborId: string;
  id: string;
  internalBootstrapServers?: string | null | undefined;
  keycloakClientId?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  /** Resolved like `broker_replicas`. */
  minInsyncReplicas: number;
  name: string;
  /**
   * Whether the brokers still run on the legacy `brokers` node pool. Filled on the detail
   * `GET` only; `false` on lists.
   */
  nodePoolLegacy?: boolean | undefined;
  nodePoolMigration?: KafkaNodePoolMigrationResponse | null | undefined;
  opaUri?: string | null | undefined;
  refreshedAt?: Date | null | undefined;
  /** Resolved like `broker_replicas`. */
  replicationFactor: number;
  /** Resolved like `broker_replicas` (absent: on). */
  schemaRegistryEnabled: boolean;
  schemaRegistryUrl?: string | null | undefined;
  size?: (KafkaSizePresetDto | (string & {})) | null | undefined;
  slug: string;
  status: string;
  /** Resolved like `broker_replicas`. */
  storageSizeGb: number;
  tieredStorage?: boolean | null | undefined;
  tokenIssuerEndpoint?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `KafkaHfServiceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfServiceResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfServiceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "authorization",
        "bootstrap_servers",
        "broker_replicas",
        "bundle_stale",
        "cluster_ca_available",
        "consumer_lag_metrics",
        "cpu_limit",
        "cpu_request",
        "created_at",
        "cruise_control",
        "description",
        "effective_volume_backend",
        "egress",
        "egress_status",
        "explicit_sizing",
        "external_access_mode",
        "external_bootstrap_servers",
        "external_listener",
        "harbor_id",
        "id",
        "internal_bootstrap_servers",
        "keycloak_client_id",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "name",
        "node_pool_legacy",
        "node_pool_migration",
        "opa_uri",
        "refreshed_at",
        "replication_factor",
        "schema_registry_enabled",
        "schema_registry_url",
        "size",
        "slug",
        "status",
        "storage_size_gb",
        "tiered_storage",
        "token_issuer_endpoint",
        "updated_at",
      ]),
      authorization: KafkaAuthorizationModeDtoSerializer.parse(
        json["authorization"],
        decodePath(path, "authorization")
      ),
      bootstrapServers:
        json["bootstrap_servers"] != null
          ? decodeString(json["bootstrap_servers"], path, "bootstrap_servers")
          : json["bootstrap_servers"],
      brokerReplicas: decodeInteger(json["broker_replicas"], path, "broker_replicas"),
      bundleStale:
        json["bundle_stale"] != null
          ? decodeBoolean(json["bundle_stale"], path, "bundle_stale")
          : undefined,
      clusterCaAvailable:
        json["cluster_ca_available"] != null
          ? decodeBoolean(json["cluster_ca_available"], path, "cluster_ca_available")
          : undefined,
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      cruiseControl:
        json["cruise_control"] != null
          ? decodeBoolean(json["cruise_control"], path, "cruise_control")
          : json["cruise_control"],
      description: decodeString(json["description"], path, "description"),
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
      explicitSizing:
        json["explicit_sizing"] != null
          ? decodeList(
              json["explicit_sizing"],
              path,
              "explicit_sizing",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      externalAccessMode:
        json["external_access_mode"] != null
          ? KafkaExternalAccessModeDtoSerializer.parse(
              json["external_access_mode"],
              decodePath(path, "external_access_mode")
            )
          : json["external_access_mode"],
      externalBootstrapServers:
        json["external_bootstrap_servers"] != null
          ? decodeString(
              json["external_bootstrap_servers"],
              path,
              "external_bootstrap_servers"
            )
          : json["external_bootstrap_servers"],
      externalListener:
        json["external_listener"] != null
          ? KafkaExternalListenerDtoSerializer.parse(
              json["external_listener"],
              decodePath(path, "external_listener")
            )
          : json["external_listener"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      internalBootstrapServers:
        json["internal_bootstrap_servers"] != null
          ? decodeString(
              json["internal_bootstrap_servers"],
              path,
              "internal_bootstrap_servers"
            )
          : json["internal_bootstrap_servers"],
      keycloakClientId:
        json["keycloak_client_id"] != null
          ? decodeString(json["keycloak_client_id"], path, "keycloak_client_id")
          : json["keycloak_client_id"],
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      minInsyncReplicas: decodeInteger(
        json["min_insync_replicas"],
        path,
        "min_insync_replicas"
      ),
      name: decodeString(json["name"], path, "name"),
      nodePoolLegacy:
        json["node_pool_legacy"] != null
          ? decodeBoolean(json["node_pool_legacy"], path, "node_pool_legacy")
          : undefined,
      nodePoolMigration:
        json["node_pool_migration"] != null
          ? KafkaNodePoolMigrationResponseSerializer.parse(
              json["node_pool_migration"],
              decodePath(path, "node_pool_migration")
            )
          : json["node_pool_migration"],
      opaUri:
        json["opa_uri"] != null
          ? decodeString(json["opa_uri"], path, "opa_uri")
          : json["opa_uri"],
      refreshedAt:
        json["refreshed_at"] != null
          ? decodeDateTime(json["refreshed_at"], path, "refreshed_at")
          : json["refreshed_at"],
      replicationFactor: decodeInteger(
        json["replication_factor"],
        path,
        "replication_factor"
      ),
      schemaRegistryEnabled: decodeBoolean(
        json["schema_registry_enabled"],
        path,
        "schema_registry_enabled"
      ),
      schemaRegistryUrl:
        json["schema_registry_url"] != null
          ? decodeString(json["schema_registry_url"], path, "schema_registry_url")
          : json["schema_registry_url"],
      size:
        json["size"] != null
          ? KafkaSizePresetDtoSerializer.parse(json["size"], decodePath(path, "size"))
          : json["size"],
      slug: decodeString(json["slug"], path, "slug"),
      status: decodeString(json["status"], path, "status"),
      storageSizeGb: decodeInteger(json["storage_size_gb"], path, "storage_size_gb"),
      tieredStorage:
        json["tiered_storage"] != null
          ? decodeBoolean(json["tiered_storage"], path, "tiered_storage")
          : json["tiered_storage"],
      tokenIssuerEndpoint:
        json["token_issuer_endpoint"] != null
          ? decodeString(json["token_issuer_endpoint"], path, "token_issuer_endpoint")
          : json["token_issuer_endpoint"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: KafkaHfServiceResponse): any {
    return {
      ...extraProperties(value, [
        "authorization",
        "bootstrapServers",
        "brokerReplicas",
        "bundleStale",
        "clusterCaAvailable",
        "consumerLagMetrics",
        "cpuLimit",
        "cpuRequest",
        "createdAt",
        "cruiseControl",
        "description",
        "effectiveVolumeBackend",
        "egress",
        "egressStatus",
        "explicitSizing",
        "externalAccessMode",
        "externalBootstrapServers",
        "externalListener",
        "harborId",
        "id",
        "internalBootstrapServers",
        "keycloakClientId",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "name",
        "nodePoolLegacy",
        "nodePoolMigration",
        "opaUri",
        "refreshedAt",
        "replicationFactor",
        "schemaRegistryEnabled",
        "schemaRegistryUrl",
        "size",
        "slug",
        "status",
        "storageSizeGb",
        "tieredStorage",
        "tokenIssuerEndpoint",
        "updatedAt",
      ]),
      authorization: KafkaAuthorizationModeDtoSerializer.serialize(value.authorization),
      bootstrap_servers: value.bootstrapServers,
      broker_replicas: value.brokerReplicas,
      bundle_stale: value.bundleStale,
      cluster_ca_available: value.clusterCaAvailable,
      consumer_lag_metrics: value.consumerLagMetrics,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      created_at: value.createdAt,
      cruise_control: value.cruiseControl,
      description: value.description,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      explicit_sizing: value.explicitSizing,
      external_access_mode:
        value.externalAccessMode != null
          ? KafkaExternalAccessModeDtoSerializer.serialize(value.externalAccessMode)
          : value.externalAccessMode,
      external_bootstrap_servers: value.externalBootstrapServers,
      external_listener:
        value.externalListener != null
          ? KafkaExternalListenerDtoSerializer.serialize(value.externalListener)
          : value.externalListener,
      harbor_id: value.harborId,
      id: value.id,
      internal_bootstrap_servers: value.internalBootstrapServers,
      keycloak_client_id: value.keycloakClientId,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      min_insync_replicas: value.minInsyncReplicas,
      name: value.name,
      node_pool_legacy: value.nodePoolLegacy,
      node_pool_migration:
        value.nodePoolMigration != null
          ? KafkaNodePoolMigrationResponseSerializer.serialize(value.nodePoolMigration)
          : value.nodePoolMigration,
      opa_uri: value.opaUri,
      refreshed_at: value.refreshedAt,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      schema_registry_url: value.schemaRegistryUrl,
      size:
        value.size != null
          ? KafkaSizePresetDtoSerializer.serialize(value.size)
          : value.size,
      slug: value.slug,
      status: value.status,
      storage_size_gb: value.storageSizeGb,
      tiered_storage: value.tieredStorage,
      token_issuer_endpoint: value.tokenIssuerEndpoint,
      updated_at: value.updatedAt,
    };
  },
};
