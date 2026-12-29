// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Edit a registry proxy: only its attached egress lists. */
export interface PatchRegistryProxyRequestBody {
  egress?: WorkloadEgress | null | undefined;
}

/** Converts `PatchRegistryProxyRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchRegistryProxyRequestBodySerializer = {
  parse(json: any, path = "$"): PatchRegistryProxyRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["egress"]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
    };
  },

  serialize(value: PatchRegistryProxyRequestBody): any {
    return {
      ...extraProperties(value, ["egress"]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
    };
  },
};
