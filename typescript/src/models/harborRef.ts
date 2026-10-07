// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): HarborRef {
    return {
      ...extraProperties(json, ["name", "namespace"]),
      name: json["name"],
      namespace: json["namespace"],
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
