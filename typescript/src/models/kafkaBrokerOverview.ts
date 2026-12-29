// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type KafkaBrokerNode, KafkaBrokerNodeSerializer } from "./kafkaBrokerNode.js";
import {
  type KafkaBrokerReachability,
  KafkaBrokerReachabilitySerializer,
} from "./kafkaBrokerReachability.js";

export interface KafkaBrokerOverview {
  brokers: KafkaBrokerNode[];
  clusterId?: string | null | undefined;
  controllerId?: number | null | undefined;
  partitionCount: number;
  reachability: KafkaBrokerReachability | (string & {});
  /** From the broker, or from the console's records when it cannot be reached. */
  topicCount: number;
}

/** Converts `KafkaBrokerOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaBrokerOverviewSerializer = {
  parse(json: any, path = "$"): KafkaBrokerOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "brokers",
        "cluster_id",
        "controller_id",
        "partition_count",
        "reachability",
        "topic_count",
      ]),
      brokers: decodeList(
        json["brokers"],
        path,
        "brokers",
        (item: any, p: string, i: number) =>
          KafkaBrokerNodeSerializer.parse(item, decodePath(p, i))
      ),
      clusterId:
        json["cluster_id"] != null
          ? decodeString(json["cluster_id"], path, "cluster_id")
          : json["cluster_id"],
      controllerId:
        json["controller_id"] != null
          ? decodeInteger(json["controller_id"], path, "controller_id")
          : json["controller_id"],
      partitionCount: decodeInteger(json["partition_count"], path, "partition_count"),
      reachability: KafkaBrokerReachabilitySerializer.parse(
        json["reachability"],
        decodePath(path, "reachability")
      ),
      topicCount: decodeInteger(json["topic_count"], path, "topic_count"),
    };
  },

  serialize(value: KafkaBrokerOverview): any {
    return {
      ...extraProperties(value, [
        "brokers",
        "clusterId",
        "controllerId",
        "partitionCount",
        "reachability",
        "topicCount",
      ]),
      brokers: value.brokers.map((item: any) =>
        KafkaBrokerNodeSerializer.serialize(item)
      ),
      cluster_id: value.clusterId,
      controller_id: value.controllerId,
      partition_count: value.partitionCount,
      reachability: KafkaBrokerReachabilitySerializer.serialize(value.reachability),
      topic_count: value.topicCount,
    };
  },
};
