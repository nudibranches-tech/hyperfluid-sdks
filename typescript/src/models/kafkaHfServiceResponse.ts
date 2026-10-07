// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface KafkaHfServiceResponse {
  bootstrapServers?: string | null | undefined;
  brokerReplicas: number;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  createdAt: Date;
  description: string;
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
  parse(json: any): KafkaHfServiceResponse {
    return {
      ...extraProperties(json, [
        "bootstrap_servers",
        "broker_replicas",
        "cpu_limit",
        "cpu_request",
        "created_at",
        "description",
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
      bootstrapServers: json["bootstrap_servers"],
      brokerReplicas: json["broker_replicas"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      externalBootstrapServers: json["external_bootstrap_servers"],
      harborId: json["harbor_id"],
      id: json["id"],
      internalBootstrapServers: json["internal_bootstrap_servers"],
      keycloakClientId: json["keycloak_client_id"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      minInsyncReplicas: json["min_insync_replicas"],
      name: json["name"],
      opaUri: json["opa_uri"],
      refreshedAt:
        json["refreshed_at"] != null
          ? parseDateTime(json["refreshed_at"])
          : json["refreshed_at"],
      replicationFactor: json["replication_factor"],
      schemaRegistryEnabled: json["schema_registry_enabled"],
      schemaRegistryUrl: json["schema_registry_url"],
      slug: json["slug"],
      status: json["status"],
      storageSizeGb: json["storage_size_gb"],
      tokenIssuerEndpoint: json["token_issuer_endpoint"],
      updatedAt: parseDateTime(json["updated_at"]),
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
