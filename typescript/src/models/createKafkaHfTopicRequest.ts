// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject, decodeString } from "../decode.js";

export interface CreateKafkaHfTopicRequest {
  config?: { [key: string]: string } | undefined;
  name: string;
  partitions?: number | undefined;
  /** `None` = inherit the owning KafkaHFService's `replication_factor`. */
  replicas?: number | null | undefined;
}

/** Converts `CreateKafkaHfTopicRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfTopicRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfTopicRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "name", "partitions", "replicas"]),
      config:
        json["config"] != null
          ? decodeMap(
              json["config"],
              path,
              "config",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : undefined,
      name: decodeString(json["name"], path, "name"),
      partitions:
        json["partitions"] != null
          ? decodeInteger(json["partitions"], path, "partitions")
          : undefined,
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
    };
  },

  serialize(value: CreateKafkaHfTopicRequest): any {
    return {
      ...extraProperties(value, ["config", "name", "partitions", "replicas"]),
      config: value.config,
      name: value.name,
      partitions: value.partitions,
      replicas: value.replicas,
    };
  },
};
