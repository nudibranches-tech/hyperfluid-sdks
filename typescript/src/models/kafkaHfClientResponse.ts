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
  type KafkaClientQuotasDto,
  KafkaClientQuotasDtoSerializer,
} from "./kafkaClientQuotasDto.js";
import {
  type KafkaClientRoleDto,
  KafkaClientRoleDtoSerializer,
} from "./kafkaClientRoleDto.js";
import { type KafkaHfPhase, KafkaHfPhaseSerializer } from "./kafkaHfPhase.js";
import {
  type KafkaRegistryAccessDto,
  KafkaRegistryAccessDtoSerializer,
} from "./kafkaRegistryAccessDto.js";

export interface KafkaHfClientResponse {
  createdAt: Date;
  description?: string | null | undefined;
  id: string;
  kafkaServiceId: string;
  keycloakClientId?: string | null | undefined;
  message?: string | null | undefined;
  name: string;
  phase: KafkaHfPhase | (string & {});
  principal?: string | null | undefined;
  quotas?: KafkaClientQuotasDto | null | undefined;
  registryAccess?: (KafkaRegistryAccessDto | (string & {})) | null | undefined;
  role: KafkaClientRoleDto | (string & {});
  /**
   * Whether `reveal` would show a secret now: the client is ready and its current secret
   * version was not shown yet.
   */
  secretRevealable: boolean;
  /** Raised each time the platform creates a new secret for the client. */
  secretVersion: number;
  updatedAt: Date;
}

/** Converts `KafkaHfClientResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfClientResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfClientResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "id",
        "kafka_service_id",
        "keycloak_client_id",
        "message",
        "name",
        "phase",
        "principal",
        "quotas",
        "registry_access",
        "role",
        "secret_revealable",
        "secret_version",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      kafkaServiceId: decodeString(json["kafka_service_id"], path, "kafka_service_id"),
      keycloakClientId:
        json["keycloak_client_id"] != null
          ? decodeString(json["keycloak_client_id"], path, "keycloak_client_id")
          : json["keycloak_client_id"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase: KafkaHfPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      principal:
        json["principal"] != null
          ? decodeString(json["principal"], path, "principal")
          : json["principal"],
      quotas:
        json["quotas"] != null
          ? KafkaClientQuotasDtoSerializer.parse(
              json["quotas"],
              decodePath(path, "quotas")
            )
          : json["quotas"],
      registryAccess:
        json["registry_access"] != null
          ? KafkaRegistryAccessDtoSerializer.parse(
              json["registry_access"],
              decodePath(path, "registry_access")
            )
          : json["registry_access"],
      role: KafkaClientRoleDtoSerializer.parse(json["role"], decodePath(path, "role")),
      secretRevealable: decodeBoolean(
        json["secret_revealable"],
        path,
        "secret_revealable"
      ),
      secretVersion: decodeInteger(json["secret_version"], path, "secret_version"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: KafkaHfClientResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "description",
        "id",
        "kafkaServiceId",
        "keycloakClientId",
        "message",
        "name",
        "phase",
        "principal",
        "quotas",
        "registryAccess",
        "role",
        "secretRevealable",
        "secretVersion",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      description: value.description,
      id: value.id,
      kafka_service_id: value.kafkaServiceId,
      keycloak_client_id: value.keycloakClientId,
      message: value.message,
      name: value.name,
      phase: KafkaHfPhaseSerializer.serialize(value.phase),
      principal: value.principal,
      quotas:
        value.quotas != null
          ? KafkaClientQuotasDtoSerializer.serialize(value.quotas)
          : value.quotas,
      registry_access:
        value.registryAccess != null
          ? KafkaRegistryAccessDtoSerializer.serialize(value.registryAccess)
          : value.registryAccess,
      role: KafkaClientRoleDtoSerializer.serialize(value.role),
      secret_revealable: value.secretRevealable,
      secret_version: value.secretVersion,
      updated_at: value.updatedAt,
    };
  },
};
