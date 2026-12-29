// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaHfClientResponse,
  KafkaHfClientResponseSerializer,
} from "./kafkaHfClientResponse.js";

export interface KafkaHfClientsPage {
  data: KafkaHfClientResponse[];
  limit: number;
  page: number;
  /** Clients matching the search, across every page. */
  total: number;
}

/** Converts `KafkaHfClientsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfClientsPageSerializer = {
  parse(json: any, path = "$"): KafkaHfClientsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        KafkaHfClientResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: KafkaHfClientsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        KafkaHfClientResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
