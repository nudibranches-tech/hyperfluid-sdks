// this file is @generated
import { extraProperties } from "../json.js";

export interface DiscoveryResponse {
  providersV1: string;
}

/** Converts `DiscoveryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiscoveryResponseSerializer = {
  parse(json: any): DiscoveryResponse {
    return {
      ...extraProperties(json, ["providers.v1"]),
      providersV1: json["providers.v1"],
    };
  },

  serialize(value: DiscoveryResponse): any {
    return {
      ...extraProperties(value, ["providersV1"]),
      "providers.v1": value.providersV1,
    };
  },
};
