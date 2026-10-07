// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
  parse(json: any): KafkaHfTopicResponse {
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
      config: json["config"],
      createdAt: parseDateTime(json["created_at"]),
      id: json["id"],
      kafkaServiceId: json["kafka_service_id"],
      message: json["message"],
      name: json["name"],
      observedPartitions: json["observed_partitions"],
      observedReplicas: json["observed_replicas"],
      partitions: json["partitions"],
      replicas: json["replicas"],
      status: json["status"],
      topicId: json["topic_id"],
      updatedAt: parseDateTime(json["updated_at"]),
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
