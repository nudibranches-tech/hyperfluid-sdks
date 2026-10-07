// this file is @generated
import { extraProperties } from "../json.js";

export interface KafkaTopicInfo {
  cleanupPolicy?: string | null | undefined;
  name: string;
  partitions: number;
  replicationFactor: number;
  retentionMs?: number | null | undefined;
}

/** Converts `KafkaTopicInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTopicInfoSerializer = {
  parse(json: any): KafkaTopicInfo {
    return {
      ...extraProperties(json, [
        "cleanup_policy",
        "name",
        "partitions",
        "replication_factor",
        "retention_ms",
      ]),
      cleanupPolicy: json["cleanup_policy"],
      name: json["name"],
      partitions: json["partitions"],
      replicationFactor: json["replication_factor"],
      retentionMs: json["retention_ms"],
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
