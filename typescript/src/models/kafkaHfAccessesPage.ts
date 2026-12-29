// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaHfAccessResponse,
  KafkaHfAccessResponseSerializer,
} from "./kafkaHfAccessResponse.js";

export interface KafkaHfAccessesPage {
  data: KafkaHfAccessResponse[];
  limit: number;
  page: number;
  /** Accesses matching the filters, across every page. */
  total: number;
}

/** Converts `KafkaHfAccessesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfAccessesPageSerializer = {
  parse(json: any, path = "$"): KafkaHfAccessesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        KafkaHfAccessResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: KafkaHfAccessesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        KafkaHfAccessResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
