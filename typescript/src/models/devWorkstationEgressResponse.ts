// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/**
 * The egress lists attached to a workstation, and what is in force for them: mode, compliance and
 * the status of each item. `status` is `null` until the lists are first applied.
 */
export interface DevWorkstationEgressResponse {
  egress?: WorkloadEgress | null | undefined;
  status?: WorkloadEgressStatus | null | undefined;
}

/** Converts `DevWorkstationEgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationEgressResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationEgressResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["egress", "status"]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      status:
        json["status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["status"],
              decodePath(path, "status")
            )
          : json["status"],
    };
  },

  serialize(value: DevWorkstationEgressResponse): any {
    return {
      ...extraProperties(value, ["egress", "status"]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      status:
        value.status != null
          ? WorkloadEgressStatusSerializer.serialize(value.status)
          : value.status,
    };
  },
};
