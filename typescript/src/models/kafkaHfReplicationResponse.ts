// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type KafkaHfReplicationPhase,
  KafkaHfReplicationPhaseSerializer,
} from "./kafkaHfReplicationPhase.js";
import {
  type ReplicationConnectorResponse,
  ReplicationConnectorResponseSerializer,
} from "./replicationConnectorResponse.js";

export interface KafkaHfReplicationResponse {
  /** The MirrorMaker 2 connectors and their tasks, as the platform last reported them. */
  connectors: ReplicationConnectorResponse[];
  createdAt: Date;
  groupsPattern?: string | null | undefined;
  /** The environment of the target cluster, where the replication lives. */
  harborId: string;
  id: string;
  message?: string | null | undefined;
  name: string;
  phase: KafkaHfReplicationPhase | (string & {});
  /** As set; absent means the target's effective replication factor. */
  replicationFactor?: number | null | undefined;
  sourceKafkaServiceId: string;
  /** As set; absent means the group offsets are synchronized. */
  syncGroupOffsets?: boolean | null | undefined;
  targetKafkaServiceId: string;
  topicsExcludePattern?: string | null | undefined;
  topicsPattern: string;
  updatedAt: Date;
}

/** Converts `KafkaHfReplicationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfReplicationResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfReplicationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connectors",
        "created_at",
        "groups_pattern",
        "harbor_id",
        "id",
        "message",
        "name",
        "phase",
        "replication_factor",
        "source_kafka_service_id",
        "sync_group_offsets",
        "target_kafka_service_id",
        "topics_exclude_pattern",
        "topics_pattern",
        "updated_at",
      ]),
      connectors: decodeList(
        json["connectors"],
        path,
        "connectors",
        (item: any, p: string, i: number) =>
          ReplicationConnectorResponseSerializer.parse(item, decodePath(p, i))
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      groupsPattern:
        json["groups_pattern"] != null
          ? decodeString(json["groups_pattern"], path, "groups_pattern")
          : json["groups_pattern"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase: KafkaHfReplicationPhaseSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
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
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: KafkaHfReplicationResponse): any {
    return {
      ...extraProperties(value, [
        "connectors",
        "createdAt",
        "groupsPattern",
        "harborId",
        "id",
        "message",
        "name",
        "phase",
        "replicationFactor",
        "sourceKafkaServiceId",
        "syncGroupOffsets",
        "targetKafkaServiceId",
        "topicsExcludePattern",
        "topicsPattern",
        "updatedAt",
      ]),
      connectors: value.connectors.map((item: any) =>
        ReplicationConnectorResponseSerializer.serialize(item)
      ),
      created_at: value.createdAt,
      groups_pattern: value.groupsPattern,
      harbor_id: value.harborId,
      id: value.id,
      message: value.message,
      name: value.name,
      phase: KafkaHfReplicationPhaseSerializer.serialize(value.phase),
      replication_factor: value.replicationFactor,
      source_kafka_service_id: value.sourceKafkaServiceId,
      sync_group_offsets: value.syncGroupOffsets,
      target_kafka_service_id: value.targetKafkaServiceId,
      topics_exclude_pattern: value.topicsExcludePattern,
      topics_pattern: value.topicsPattern,
      updated_at: value.updatedAt,
    };
  },
};
