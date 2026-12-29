// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/** One workload of an environment, as the workload list names it. */
export interface WorkloadSelector {
  kind: WorkloadKind;
  name: string;
  namespace: string;
}

/** Converts `WorkloadSelector` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadSelectorSerializer = {
  parse(json: any, path = "$"): WorkloadSelector {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "namespace"]),
      kind: WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
    };
  },

  serialize(value: WorkloadSelector): any {
    return {
      ...extraProperties(value, ["kind", "name", "namespace"]),
      kind: WorkloadKindSerializer.serialize(value.kind),
      name: value.name,
      namespace: value.namespace,
    };
  },
};
