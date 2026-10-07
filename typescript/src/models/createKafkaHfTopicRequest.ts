// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateKafkaHfTopicRequest {
  config?: { [key: string]: string } | undefined;
  name: string;
  partitions?: number | undefined;
  /** `None` = inherit the owning KafkaHFService's `replication_factor`. */
  replicas?: number | null | undefined;
}

/** Converts `CreateKafkaHfTopicRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfTopicRequestSerializer = {
  parse(json: any): CreateKafkaHfTopicRequest {
    return {
      ...extraProperties(json, ["config", "name", "partitions", "replicas"]),
      config: json["config"],
      name: json["name"],
      partitions: json["partitions"],
      replicas: json["replicas"],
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
