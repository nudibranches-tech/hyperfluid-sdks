// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CreateKafkaHfReplicationRequest {
  /** The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none. */
  groupsPattern?: string | null | undefined;
  /** A DNS label of at most 63 characters, unique in the environment. */
  name: string;
  /** 1 to 10. Absent: the target's effective replication factor. */
  replicationFactor?: number | null | undefined;
  /**
   * The cluster to replicate from: of the same organization, in this environment or
   * another (then the caller needs `kafka_hf_topic:read_messages` and
   * `kafka_hf_access:create` on it). In `grants` authorization mode.
   */
  sourceKafkaServiceId: string;
  /** Absent: true. */
  syncGroupOffsets?: boolean | null | undefined;
  /** The cluster to replicate into: in this environment, in `grants` authorization mode. */
  targetKafkaServiceId: string;
  /**
   * A regular expression of topics to leave out; the platform's internal topics are always
   * left out.
   */
  topicsExcludePattern?: string | null | undefined;
  /**
   * `|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally
   * followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`.
   */
  topicsPattern: string;
}

/** Converts `CreateKafkaHfReplicationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfReplicationRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfReplicationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "groups_pattern",
        "name",
        "replication_factor",
        "source_kafka_service_id",
        "sync_group_offsets",
        "target_kafka_service_id",
        "topics_exclude_pattern",
        "topics_pattern",
      ]),
      groupsPattern:
        json["groups_pattern"] != null
          ? decodeString(json["groups_pattern"], path, "groups_pattern")
          : json["groups_pattern"],
      name: decodeString(json["name"], path, "name"),
      replicationFactor:
        json["replication_factor"] != null
          ? decodeInteger(json["replication_factor"], path, "replication_factor")
          : json["replication_factor"],
      sourceKafkaServiceId: decodeString(
        json["source_kafka_service_id"],
        path,
        "source_kafka_service_id"
      ),
      syncGroupOffsets:
        json["sync_group_offsets"] != null
          ? decodeBoolean(json["sync_group_offsets"], path, "sync_group_offsets")
          : json["sync_group_offsets"],
      targetKafkaServiceId: decodeString(
        json["target_kafka_service_id"],
        path,
        "target_kafka_service_id"
      ),
      topicsExcludePattern:
        json["topics_exclude_pattern"] != null
          ? decodeString(json["topics_exclude_pattern"], path, "topics_exclude_pattern")
          : json["topics_exclude_pattern"],
      topicsPattern: decodeString(json["topics_pattern"], path, "topics_pattern"),
    };
  },

  serialize(value: CreateKafkaHfReplicationRequest): any {
    return {
      ...extraProperties(value, [
        "groupsPattern",
        "name",
        "replicationFactor",
        "sourceKafkaServiceId",
        "syncGroupOffsets",
        "targetKafkaServiceId",
        "topicsExcludePattern",
        "topicsPattern",
      ]),
      groups_pattern: value.groupsPattern,
      name: value.name,
      replication_factor: value.replicationFactor,
      source_kafka_service_id: value.sourceKafkaServiceId,
      sync_group_offsets: value.syncGroupOffsets,
      target_kafka_service_id: value.targetKafkaServiceId,
      topics_exclude_pattern: value.topicsExcludePattern,
      topics_pattern: value.topicsPattern,
    };
  },
};
