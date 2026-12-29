// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/**
 * Update of a workstation's egress settings: the egress lists of its
 * environment attached to it. `egress` absent leaves them
 * unchanged; present replaces them (an empty list detaches every list).
 */
export interface UpdateDevWorkstationNetworkRequest {
  egress?: WorkloadEgress | null | undefined;
}

/** Converts `UpdateDevWorkstationNetworkRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDevWorkstationNetworkRequestSerializer = {
  parse(json: any, path = "$"): UpdateDevWorkstationNetworkRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["egress"]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
    };
  },

  serialize(value: UpdateDevWorkstationNetworkRequest): any {
    return {
      ...extraProperties(value, ["egress"]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
    };
  },
};
