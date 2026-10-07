// this file is @generated
import { extraProperties } from "../json.js";
import {
  type KafkaConsumerGroup,
  KafkaConsumerGroupSerializer,
} from "./kafkaConsumerGroup.js";
import { type KafkaTopicInfo, KafkaTopicInfoSerializer } from "./kafkaTopicInfo.js";
/** Dynamic metadata about the Kafka cluster (stored as JSONB) */
export interface KafkaMetadata {
  clusterId?: string | null | undefined;
  consumerGroups?: KafkaConsumerGroup[] | undefined;
  topics?: KafkaTopicInfo[] | undefined;
}

/** Converts `KafkaMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaMetadataSerializer = {
  parse(json: any): KafkaMetadata {
    return {
      ...extraProperties(json, ["cluster_id", "consumer_groups", "topics"]),
      clusterId: json["cluster_id"],
      consumerGroups:
        json["consumer_groups"] != null
          ? json["consumer_groups"].map((item: any) =>
              KafkaConsumerGroupSerializer.parse(item)
            )
          : undefined,
      topics:
        json["topics"] != null
          ? json["topics"].map((item: any) => KafkaTopicInfoSerializer.parse(item))
          : undefined,
    };
  },

  serialize(value: KafkaMetadata): any {
    return {
      ...extraProperties(value, ["clusterId", "consumerGroups", "topics"]),
      cluster_id: value.clusterId,
      consumer_groups:
        value.consumerGroups != null
          ? value.consumerGroups.map((item: any) =>
              KafkaConsumerGroupSerializer.serialize(item)
            )
          : undefined,
      topics:
        value.topics != null
          ? value.topics.map((item: any) => KafkaTopicInfoSerializer.serialize(item))
          : undefined,
    };
  },
};
