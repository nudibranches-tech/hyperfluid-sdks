// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type StreamConnectorResponse,
  StreamConnectorResponseSerializer,
} from "./streamConnectorResponse.js";
/**
 * One page of connectors and the total matching the same filters. A list carries no task
 * traces: read the connector for them.
 */
export interface StreamConnectorsPage {
  data: StreamConnectorResponse[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `StreamConnectorsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorsPageSerializer = {
  parse(json: any, path = "$"): StreamConnectorsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        StreamConnectorResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: StreamConnectorsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        StreamConnectorResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
