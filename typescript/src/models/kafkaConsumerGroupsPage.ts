// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaConsumerGroupSummary,
  KafkaConsumerGroupSummarySerializer,
} from "./kafkaConsumerGroupSummary.js";
import {
  type KafkaGroupsReachability,
  KafkaGroupsReachabilitySerializer,
} from "./kafkaGroupsReachability.js";

export interface KafkaConsumerGroupsPage {
  data: KafkaConsumerGroupSummary[];
  limit: number;
  page: number;
  reachability: KafkaGroupsReachability | (string & {});
  total: number;
}

/** Converts `KafkaConsumerGroupsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupsPageSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "reachability", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        KafkaConsumerGroupSummarySerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      reachability: KafkaGroupsReachabilitySerializer.parse(
        json["reachability"],
        decodePath(path, "reachability")
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: KafkaConsumerGroupsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "reachability", "total"]),
      data: value.data.map((item: any) =>
        KafkaConsumerGroupSummarySerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      reachability: KafkaGroupsReachabilitySerializer.serialize(value.reachability),
      total: value.total,
    };
  },
};
