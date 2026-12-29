// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A field absent keeps its value; `null` clears an optional one. The source, the target and
 * the name cannot change.
 */
export interface UpdateKafkaHfReplicationRequest {
  groupsPattern?: string | null | undefined;
  replicationFactor?: number | null | undefined;
  syncGroupOffsets?: boolean | null | undefined;
  topicsExcludePattern?: string | null | undefined;
  topicsPattern?: string | null | undefined;
}

/** Converts `UpdateKafkaHfReplicationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfReplicationRequestSerializer = {
  parse(json: any, path = "$"): UpdateKafkaHfReplicationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "groups_pattern",
        "replication_factor",
        "sync_group_offsets",
        "topics_exclude_pattern",
        "topics_pattern",
      ]),
      groupsPattern:
        json["groups_pattern"] != null
          ? decodeString(json["groups_pattern"], path, "groups_pattern")
          : json["groups_pattern"],
      replicationFactor:
        json["replication_factor"] != null
          ? decodeInteger(json["replication_factor"], path, "replication_factor")
          : json["replication_factor"],
      syncGroupOffsets:
        json["sync_group_offsets"] != null
          ? decodeBoolean(json["sync_group_offsets"], path, "sync_group_offsets")
          : json["sync_group_offsets"],
      topicsExcludePattern:
        json["topics_exclude_pattern"] != null
          ? decodeString(json["topics_exclude_pattern"], path, "topics_exclude_pattern")
          : json["topics_exclude_pattern"],
      topicsPattern:
        json["topics_pattern"] != null
          ? decodeString(json["topics_pattern"], path, "topics_pattern")
          : json["topics_pattern"],
    };
  },

  serialize(value: UpdateKafkaHfReplicationRequest): any {
    return {
      ...extraProperties(value, [
        "groupsPattern",
        "replicationFactor",
        "syncGroupOffsets",
        "topicsExcludePattern",
        "topicsPattern",
      ]),
      groups_pattern: value.groupsPattern,
      replication_factor: value.replicationFactor,
      sync_group_offsets: value.syncGroupOffsets,
      topics_exclude_pattern: value.topicsExcludePattern,
      topics_pattern: value.topicsPattern,
    };
  },
};
