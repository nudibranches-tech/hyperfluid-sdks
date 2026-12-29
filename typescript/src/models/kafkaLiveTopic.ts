// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type KafkaManagedTopicRef,
  KafkaManagedTopicRefSerializer,
} from "./kafkaManagedTopicRef.js";
import { type KafkaTopicDrift, KafkaTopicDriftSerializer } from "./kafkaTopicDrift.js";

export interface KafkaLiveTopic {
  drift: KafkaTopicDrift | (string & {});
  internal: boolean;
  managed?: KafkaManagedTopicRef | null | undefined;
  name: string;
  partitions: number;
  replicationFactor: number;
  sizeBytes?: number | null | undefined;
}

/** Converts `KafkaLiveTopic` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaLiveTopicSerializer = {
  parse(json: any, path = "$"): KafkaLiveTopic {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "drift",
        "internal",
        "managed",
        "name",
        "partitions",
        "replication_factor",
        "size_bytes",
      ]),
      drift: KafkaTopicDriftSerializer.parse(json["drift"], decodePath(path, "drift")),
      internal: decodeBoolean(json["internal"], path, "internal"),
      managed:
        json["managed"] != null
          ? KafkaManagedTopicRefSerializer.parse(
              json["managed"],
              decodePath(path, "managed")
            )
          : json["managed"],
      name: decodeString(json["name"], path, "name"),
      partitions: decodeInteger(json["partitions"], path, "partitions"),
      replicationFactor: decodeInteger(
        json["replication_factor"],
        path,
        "replication_factor"
      ),
      sizeBytes:
        json["size_bytes"] != null
          ? decodeInteger(json["size_bytes"], path, "size_bytes")
          : json["size_bytes"],
    };
  },

  serialize(value: KafkaLiveTopic): any {
    return {
      ...extraProperties(value, [
        "drift",
        "internal",
        "managed",
        "name",
        "partitions",
        "replicationFactor",
        "sizeBytes",
      ]),
      drift: KafkaTopicDriftSerializer.serialize(value.drift),
      internal: value.internal,
      managed:
        value.managed != null
          ? KafkaManagedTopicRefSerializer.serialize(value.managed)
          : value.managed,
      name: value.name,
      partitions: value.partitions,
      replication_factor: value.replicationFactor,
      size_bytes: value.sizeBytes,
    };
  },
};
