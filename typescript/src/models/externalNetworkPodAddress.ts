// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One address a pod of the app holds on the network. */
export interface ExternalNetworkPodAddress {
  address: string;
  mac: string;
  name: string;
}

/** Converts `ExternalNetworkPodAddress` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalNetworkPodAddressSerializer = {
  parse(json: any, path = "$"): ExternalNetworkPodAddress {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["address", "mac", "name"]),
      address: decodeString(json["address"], path, "address"),
      mac: decodeString(json["mac"], path, "mac"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: ExternalNetworkPodAddress): any {
    return {
      ...extraProperties(value, ["address", "mac", "name"]),
      address: value.address,
      mac: value.mac,
      name: value.name,
    };
  },
};
