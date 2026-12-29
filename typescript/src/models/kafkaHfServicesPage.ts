// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaHfServiceResponse,
  KafkaHfServiceResponseSerializer,
} from "./kafkaHfServiceResponse.js";
/** One page of clusters, with the total matching the same search. */
export interface KafkaHfServicesPage {
  data: KafkaHfServiceResponse[];
  limit: number;
  page: number;
  /** Clusters matching the search across every page. */
  total: number;
}

/** Converts `KafkaHfServicesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfServicesPageSerializer = {
  parse(json: any, path = "$"): KafkaHfServicesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        KafkaHfServiceResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: KafkaHfServicesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        KafkaHfServiceResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
