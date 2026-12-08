// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type NetworkIsolationView,
  NetworkIsolationViewSerializer,
} from "./networkIsolationView.js";

export interface SetHarborNetworkIsolationRequest {
  networkIsolation: NetworkIsolationView;
}

/** Converts `SetHarborNetworkIsolationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetHarborNetworkIsolationRequestSerializer = {
  parse(json: any, path = "$"): SetHarborNetworkIsolationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["network_isolation"]),
      networkIsolation: NetworkIsolationViewSerializer.parse(
        json["network_isolation"],
        decodePath(path, "network_isolation")
      ),
    };
  },

  serialize(value: SetHarborNetworkIsolationRequest): any {
    return {
      ...extraProperties(value, ["networkIsolation"]),
      network_isolation: NetworkIsolationViewSerializer.serialize(value.networkIsolation),
    };
  },
};
