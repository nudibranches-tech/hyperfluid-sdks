// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaBrokerReachability,
  KafkaBrokerReachabilitySerializer,
} from "./kafkaBrokerReachability.js";
import { type KafkaLiveTopic, KafkaLiveTopicSerializer } from "./kafkaLiveTopic.js";

export interface KafkaLiveTopicsPage {
  data: KafkaLiveTopic[];
  limit: number;
  page: number;
  reachability: KafkaBrokerReachability | (string & {});
  total: number;
}

/** Converts `KafkaLiveTopicsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaLiveTopicsPageSerializer = {
  parse(json: any, path = "$"): KafkaLiveTopicsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "reachability", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        KafkaLiveTopicSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      reachability: KafkaBrokerReachabilitySerializer.parse(
        json["reachability"],
        decodePath(path, "reachability")
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: KafkaLiveTopicsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "reachability", "total"]),
      data: value.data.map((item: any) => KafkaLiveTopicSerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      reachability: KafkaBrokerReachabilitySerializer.serialize(value.reachability),
      total: value.total,
    };
  },
};
