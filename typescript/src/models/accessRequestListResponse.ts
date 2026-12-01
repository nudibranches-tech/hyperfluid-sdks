// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AccessRequestResponse,
  AccessRequestResponseSerializer,
} from "./accessRequestResponse.js";

export interface AccessRequestListResponse {
  items: AccessRequestResponse[];
  total: number;
}

/** Converts `AccessRequestListResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestListResponseSerializer = {
  parse(json: any, path = "$"): AccessRequestListResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "total"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        AccessRequestResponseSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: AccessRequestListResponse): any {
    return {
      ...extraProperties(value, ["items", "total"]),
      items: value.items.map((item: any) =>
        AccessRequestResponseSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
