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
/** A field absent keeps its value; `null` clears it. */
export interface UpdateKafkaHfClientRequest {
  description?: string | null | undefined;
  quotas?: KafkaClientQuotasDto | null | undefined;
  registryAccess?: KafkaRegistryAccessDto | null | undefined;
}

/** Converts `UpdateKafkaHfClientRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfClientRequestSerializer = {
  parse(json: any, path = "$"): UpdateKafkaHfClientRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "quotas", "registry_access"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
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

  serialize(value: UpdateKafkaHfClientRequest): any {
    return {
      ...extraProperties(value, ["description", "quotas", "registryAccess"]),
      description: value.description,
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
