// this file is @generated
import { extraProperties } from "../json.js";
import {
  type DevWorkstationNetworkResponse,
  DevWorkstationNetworkResponseSerializer,
} from "./devWorkstationNetworkResponse.js";
/** Response for `GET /api/dev/workstations/{id}/egress` and the network PATCH. */
export interface DevWorkstationEgressResponse {
  /**
   * The FQDN allow-list the operator actually rendered into the
   * `CiliumNetworkPolicy` on its most recent successful apply.
   */
  effectiveFqdns: string[];
  network: DevWorkstationNetworkResponse;
  /**
   * `true` when the CR's `spec` has moved ahead of what the operator last
   * observed (`status.egressObservedGeneration != metadata.generation`) —
   * i.e. `effective_fqdns` may not reflect `network` yet.
   */
  pending: boolean;
}

/** Converts `DevWorkstationEgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationEgressResponseSerializer = {
  parse(json: any): DevWorkstationEgressResponse {
    return {
      ...extraProperties(json, ["effective_fqdns", "network", "pending"]),
      effectiveFqdns: json["effective_fqdns"],
      network: DevWorkstationNetworkResponseSerializer.parse(json["network"]),
      pending: json["pending"],
    };
  },

  serialize(value: DevWorkstationEgressResponse): any {
    return {
      ...extraProperties(value, ["effectiveFqdns", "network", "pending"]),
      effective_fqdns: value.effectiveFqdns,
      network: DevWorkstationNetworkResponseSerializer.serialize(value.network),
      pending: value.pending,
    };
  },
};
