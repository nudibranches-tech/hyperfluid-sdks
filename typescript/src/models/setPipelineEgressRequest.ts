// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/egress. */
export interface SetPipelineEgressRequest {
  egress?: WorkloadEgress | null | undefined;
}

/** Converts `SetPipelineEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetPipelineEgressRequestSerializer = {
  parse(json: any, path = "$"): SetPipelineEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["egress"]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
    };
  },

  serialize(value: SetPipelineEgressRequest): any {
    return {
      ...extraProperties(value, ["egress"]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
    };
  },
};
