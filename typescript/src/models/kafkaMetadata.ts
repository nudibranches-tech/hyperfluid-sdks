// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): KafkaMetadata {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cluster_id", "consumer_groups", "topics"]),
      clusterId:
        json["cluster_id"] != null
          ? decodeString(json["cluster_id"], path, "cluster_id")
          : json["cluster_id"],
      consumerGroups:
        json["consumer_groups"] != null
          ? decodeList(
              json["consumer_groups"],
              path,
              "consumer_groups",
              (item: any, p: string, i: number) =>
                KafkaConsumerGroupSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      topics:
        json["topics"] != null
          ? decodeList(
              json["topics"],
              path,
              "topics",
              (item: any, p: string, i: number) =>
                KafkaTopicInfoSerializer.parse(item, decodePath(p, i))
            )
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
