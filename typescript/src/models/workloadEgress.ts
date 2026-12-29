// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The egress lists attached to a workload. */
export interface WorkloadEgress {
  /** Names of `EgressAllowlist` objects of the workload's environment. */
  allowlists?: string[] | undefined;
}

/** Converts `WorkloadEgress` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadEgressSerializer = {
  parse(json: any, path = "$"): WorkloadEgress {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists"]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: WorkloadEgress): any {
    return {
      ...extraProperties(value, ["allowlists"]),
      allowlists: value.allowlists,
    };
  },
};
