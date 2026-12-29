// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FlinkHfSavepointResponse,
  FlinkHfSavepointResponseSerializer,
} from "./flinkHfSavepointResponse.js";

export interface FlinkHfSavepointsPage {
  data: FlinkHfSavepointResponse[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `FlinkHfSavepointsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkHfSavepointsPageSerializer = {
  parse(json: any, path = "$"): FlinkHfSavepointsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        FlinkHfSavepointResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: FlinkHfSavepointsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        FlinkHfSavepointResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
