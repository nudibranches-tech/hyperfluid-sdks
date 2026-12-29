// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EgressMode, EgressModeSerializer } from "./egressMode.js";
import {
  type WorkloadItemStatus,
  WorkloadItemStatusSerializer,
} from "./workloadItemStatus.js";

export interface WorkloadEgressStatus {
  /** Every attached list exists and every item of it is Accepted and held by the environment. */
  compliant: boolean;
  /** The workload's egress policy is in force in the `Enforced` mode. */
  enforced: boolean;
  /** Items of the attached lists and of what the environment applies. At most 200 are listed. */
  items?: WorkloadItemStatus[] | undefined;
  missingLists?: string[] | undefined;
  mode: EgressMode | (string & {});
  observedGeneration?: number | null | undefined;
}

/** Converts `WorkloadEgressStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadEgressStatusSerializer = {
  parse(json: any, path = "$"): WorkloadEgressStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "compliant",
        "enforced",
        "items",
        "missingLists",
        "mode",
        "observedGeneration",
      ]),
      compliant: decodeBoolean(json["compliant"], path, "compliant"),
      enforced: decodeBoolean(json["enforced"], path, "enforced"),
      items:
        json["items"] != null
          ? decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
              WorkloadItemStatusSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      missingLists:
        json["missingLists"] != null
          ? decodeList(
              json["missingLists"],
              path,
              "missingLists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      mode: EgressModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      observedGeneration:
        json["observedGeneration"] != null
          ? decodeInteger(json["observedGeneration"], path, "observedGeneration")
          : json["observedGeneration"],
    };
  },

  serialize(value: WorkloadEgressStatus): any {
    return {
      ...extraProperties(value, [
        "compliant",
        "enforced",
        "items",
        "missingLists",
        "mode",
        "observedGeneration",
      ]),
      compliant: value.compliant,
      enforced: value.enforced,
      items:
        value.items != null
          ? value.items.map((item: any) => WorkloadItemStatusSerializer.serialize(item))
          : undefined,
      missingLists: value.missingLists,
      mode: EgressModeSerializer.serialize(value.mode),
      observedGeneration: value.observedGeneration,
    };
  },
};
