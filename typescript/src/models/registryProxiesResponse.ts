// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type RegistryProxyResponse,
  RegistryProxyResponseSerializer,
} from "./registryProxyResponse.js";

export interface RegistryProxiesResponse {
  proxies: RegistryProxyResponse[];
}

/** Converts `RegistryProxiesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProxiesResponseSerializer = {
  parse(json: any, path = "$"): RegistryProxiesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["proxies"]),
      proxies: decodeList(
        json["proxies"],
        path,
        "proxies",
        (item: any, p: string, i: number) =>
          RegistryProxyResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RegistryProxiesResponse): any {
    return {
      ...extraProperties(value, ["proxies"]),
      proxies: value.proxies.map((item: any) =>
        RegistryProxyResponseSerializer.serialize(item)
      ),
    };
  },
};
