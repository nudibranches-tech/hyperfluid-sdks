// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";

export interface KafkaHfServiceResponse {
  bootstrapServers?: string | null | undefined;
  brokerReplicas: number;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  createdAt: Date;
  description: string;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  externalBootstrapServers?: string | null | undefined;
  harborId: string;
  id: string;
  internalBootstrapServers?: string | null | undefined;
  keycloakClientId?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  minInsyncReplicas: number;
  name: string;
  opaUri?: string | null | undefined;
  refreshedAt?: Date | null | undefined;
  replicationFactor: number;
  schemaRegistryEnabled: boolean;
  schemaRegistryUrl?: string | null | undefined;
  slug: string;
  status: string;
  storageSizeGb: number;
  tokenIssuerEndpoint?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `KafkaHfServiceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfServiceResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfServiceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bootstrap_servers",
        "broker_replicas",
        "cpu_limit",
        "cpu_request",
        "created_at",
        "description",
        "effective_volume_backend",
        "external_bootstrap_servers",
        "harbor_id",
        "id",
        "internal_bootstrap_servers",
        "keycloak_client_id",
        "memory_limit",
        "memory_request",
        "min_insync_replicas",
        "name",
        "opa_uri",
        "refreshed_at",
        "replication_factor",
        "schema_registry_enabled",
        "schema_registry_url",
        "slug",
        "status",
        "storage_size_gb",
        "token_issuer_endpoint",
        "updated_at",
      ]),
      bootstrapServers:
        json["bootstrap_servers"] != null
          ? decodeString(json["bootstrap_servers"], path, "bootstrap_servers")
          : json["bootstrap_servers"],
      brokerReplicas: decodeInteger(json["broker_replicas"], path, "broker_replicas"),
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description: decodeString(json["description"], path, "description"),
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
      externalBootstrapServers:
        json["external_bootstrap_servers"] != null
          ? decodeString(
              json["external_bootstrap_servers"],
              path,
              "external_bootstrap_servers"
            )
          : json["external_bootstrap_servers"],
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
      slug: decodeString(json["slug"], path, "slug"),
      status: decodeString(json["status"], path, "status"),
      storageSizeGb: decodeInteger(json["storage_size_gb"], path, "storage_size_gb"),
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
        "bootstrapServers",
        "brokerReplicas",
        "cpuLimit",
        "cpuRequest",
        "createdAt",
        "description",
        "effectiveVolumeBackend",
        "externalBootstrapServers",
        "harborId",
        "id",
        "internalBootstrapServers",
        "keycloakClientId",
        "memoryLimit",
        "memoryRequest",
        "minInsyncReplicas",
        "name",
        "opaUri",
        "refreshedAt",
        "replicationFactor",
        "schemaRegistryEnabled",
        "schemaRegistryUrl",
        "slug",
        "status",
        "storageSizeGb",
        "tokenIssuerEndpoint",
        "updatedAt",
      ]),
      bootstrap_servers: value.bootstrapServers,
      broker_replicas: value.brokerReplicas,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      created_at: value.createdAt,
      description: value.description,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      external_bootstrap_servers: value.externalBootstrapServers,
      harbor_id: value.harborId,
      id: value.id,
      internal_bootstrap_servers: value.internalBootstrapServers,
      keycloak_client_id: value.keycloakClientId,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      min_insync_replicas: value.minInsyncReplicas,
      name: value.name,
      opa_uri: value.opaUri,
      refreshed_at: value.refreshedAt,
      replication_factor: value.replicationFactor,
      schema_registry_enabled: value.schemaRegistryEnabled,
      schema_registry_url: value.schemaRegistryUrl,
      slug: value.slug,
      status: value.status,
      storage_size_gb: value.storageSizeGb,
      token_issuer_endpoint: value.tokenIssuerEndpoint,
      updated_at: value.updatedAt,
    };
  },
};
