// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaClientQuotasDto,
  KafkaClientQuotasDtoSerializer,
} from "./kafkaClientQuotasDto.js";
import {
  type KafkaRegistryAccessDto,
  KafkaRegistryAccessDtoSerializer,
} from "./kafkaRegistryAccessDto.js";

export interface CreateKafkaHfClientRequest {
  description?: string | null | undefined;
  /** A DNS label of at most 40 characters that does not start with `hf-`. */
  name: string;
  quotas?: KafkaClientQuotasDto | null | undefined;
  registryAccess?: KafkaRegistryAccessDto | null | undefined;
}

/** Converts `CreateKafkaHfClientRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfClientRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfClientRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name", "quotas", "registry_access"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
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
    };
  },

  serialize(value: CreateKafkaHfClientRequest): any {
    return {
      ...extraProperties(value, ["description", "name", "quotas", "registryAccess"]),
      description: value.description,
      name: value.name,
      quotas:
        value.quotas != null
          ? KafkaClientQuotasDtoSerializer.serialize(value.quotas)
          : value.quotas,
      registry_access:
        value.registryAccess != null
          ? KafkaRegistryAccessDtoSerializer.serialize(value.registryAccess)
          : value.registryAccess,
    };
  },
};
