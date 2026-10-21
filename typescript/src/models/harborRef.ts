// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Reference to the harbor (environment/project) this link belongs to. */
export interface HarborRef {
  /** Name of the harbor. */
  name: string;
  /**
   * Namespace of the referenced Harbor CR, the organization control plane
   * `hf-{org}`. The console always sets it; the operator refuses to reconcile
   * a CR without it.
   */
  namespace?: string | null | undefined;
}

/** Converts `HarborRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborRefSerializer = {
  parse(json: any, path = "$"): HarborRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "namespace"]),
      name: decodeString(json["name"], path, "name"),
      namespace:
        json["namespace"] != null
          ? decodeString(json["namespace"], path, "namespace")
          : json["namespace"],
    };
  },

  serialize(value: HarborRef): any {
    return {
      ...extraProperties(value, ["name", "namespace"]),
      name: value.name,
      namespace: value.namespace,
    };
  },
};
