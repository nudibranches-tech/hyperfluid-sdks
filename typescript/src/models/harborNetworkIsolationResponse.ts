// this file is @generated
import { extraProperties } from "../json.js";
import {
  type NetworkIsolationView,
  NetworkIsolationViewSerializer,
} from "./networkIsolationView.js";

export interface HarborNetworkIsolationResponse {
  networkIsolation: NetworkIsolationView;
}

/** Converts `HarborNetworkIsolationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborNetworkIsolationResponseSerializer = {
  parse(json: any): HarborNetworkIsolationResponse {
    return {
      ...extraProperties(json, ["network_isolation"]),
      networkIsolation: NetworkIsolationViewSerializer.parse(json["network_isolation"]),
    };
  },

  serialize(value: HarborNetworkIsolationResponse): any {
    return {
      ...extraProperties(value, ["networkIsolation"]),
      network_isolation: NetworkIsolationViewSerializer.serialize(value.networkIsolation),
    };
  },
};
