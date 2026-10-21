// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface KafkaTopicInfo {
  cleanupPolicy?: string | null | undefined;
  name: string;
  partitions: number;
  replicationFactor: number;
  retentionMs?: number | null | undefined;
}

/** Converts `KafkaTopicInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTopicInfoSerializer = {
  parse(json: any, path = "$"): KafkaTopicInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cleanup_policy",
        "name",
        "partitions",
        "replication_factor",
        "retention_ms",
      ]),
      cleanupPolicy:
        json["cleanup_policy"] != null
          ? decodeString(json["cleanup_policy"], path, "cleanup_policy")
          : json["cleanup_policy"],
      name: decodeString(json["name"], path, "name"),
      partitions: decodeInteger(json["partitions"], path, "partitions"),
      replicationFactor: decodeInteger(
        json["replication_factor"],
        path,
        "replication_factor"
      ),
      retentionMs:
        json["retention_ms"] != null
          ? decodeInteger(json["retention_ms"], path, "retention_ms")
          : json["retention_ms"],
    };
  },

  serialize(value: KafkaTopicInfo): any {
    return {
      ...extraProperties(value, [
        "cleanupPolicy",
        "name",
        "partitions",
        "replicationFactor",
        "retentionMs",
      ]),
      cleanup_policy: value.cleanupPolicy,
      name: value.name,
      partitions: value.partitions,
      replication_factor: value.replicationFactor,
      retention_ms: value.retentionMs,
    };
  },
};
