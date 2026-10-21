// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeMap,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface KafkaHfTopicResponse {
  config: { [key: string]: string };
  createdAt: Date;
  id: string;
  kafkaServiceId: string;
  message?: string | null | undefined;
  name: string;
  observedPartitions?: number | null | undefined;
  observedReplicas?: number | null | undefined;
  partitions: number;
  replicas?: number | null | undefined;
  status: string;
  topicId?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `KafkaHfTopicResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfTopicResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfTopicResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "created_at",
        "id",
        "kafka_service_id",
        "message",
        "name",
        "observed_partitions",
        "observed_replicas",
        "partitions",
        "replicas",
        "status",
        "topic_id",
        "updated_at",
      ]),
      config: decodeMap(
        json["config"],
        path,
        "config",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      id: decodeString(json["id"], path, "id"),
      kafkaServiceId: decodeString(json["kafka_service_id"], path, "kafka_service_id"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      observedPartitions:
        json["observed_partitions"] != null
          ? decodeInteger(json["observed_partitions"], path, "observed_partitions")
          : json["observed_partitions"],
      observedReplicas:
        json["observed_replicas"] != null
          ? decodeInteger(json["observed_replicas"], path, "observed_replicas")
          : json["observed_replicas"],
      partitions: decodeInteger(json["partitions"], path, "partitions"),
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      status: decodeString(json["status"], path, "status"),
      topicId:
        json["topic_id"] != null
          ? decodeString(json["topic_id"], path, "topic_id")
          : json["topic_id"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: KafkaHfTopicResponse): any {
    return {
      ...extraProperties(value, [
        "config",
        "createdAt",
        "id",
        "kafkaServiceId",
        "message",
        "name",
        "observedPartitions",
        "observedReplicas",
        "partitions",
        "replicas",
        "status",
        "topicId",
        "updatedAt",
      ]),
      config: value.config,
      created_at: value.createdAt,
      id: value.id,
      kafka_service_id: value.kafkaServiceId,
      message: value.message,
      name: value.name,
      observed_partitions: value.observedPartitions,
      observed_replicas: value.observedReplicas,
      partitions: value.partitions,
      replicas: value.replicas,
      status: value.status,
      topic_id: value.topicId,
      updated_at: value.updatedAt,
    };
  },
};
