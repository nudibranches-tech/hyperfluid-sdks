// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ExternalNetworkResponse,
  ExternalNetworkResponseSerializer,
} from "./externalNetworkResponse.js";

export interface ListExternalNetworksResponse {
  externalNetworks: ExternalNetworkResponse[];
}

/** Converts `ListExternalNetworksResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListExternalNetworksResponseSerializer = {
  parse(json: any, path = "$"): ListExternalNetworksResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["external_networks"]),
      externalNetworks: decodeList(
        json["external_networks"],
        path,
        "external_networks",
        (item: any, p: string, i: number) =>
          ExternalNetworkResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListExternalNetworksResponse): any {
    return {
      ...extraProperties(value, ["externalNetworks"]),
      external_networks: value.externalNetworks.map((item: any) =>
        ExternalNetworkResponseSerializer.serialize(item)
      ),
    };
  },
};
