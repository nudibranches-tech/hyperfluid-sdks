// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Quantities of your own, inside the platform bounds. Kubernetes quantity
 * strings: CPU as cores (`"2"`) or millicores (`"1500m"`), memory and
 * disk with a binary suffix (`"6Gi"`). Rejected with a 400 naming the
 * bound when outside `custom_bounds`.
 */
export interface RunnerFlavorDtoCustomVariant {
  /** Runner container CPU; the Docker sidecar gets half. */
  cpu: string;
  /** Docker data root size (image layers, build cache). */
  disk: string;
  kind: "custom";
  /**
   * Runner container memory; the Docker sidecar gets the same, so the
   * pod costs twice this.
   */
  memory: string;
}

/** Converts `RunnerFlavorDtoCustomVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoCustomVariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoCustomVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "disk", "kind", "memory"]),
      cpu: decodeString(json["cpu"], path, "cpu"),
      disk: decodeString(json["disk"], path, "disk"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "custom")
          : "custom",
      memory: decodeString(json["memory"], path, "memory"),
    };
  },

  serialize(value: RunnerFlavorDtoCustomVariant): any {
    return {
      ...extraProperties(value, ["cpu", "disk", "kind", "memory"]),
      cpu: value.cpu,
      disk: value.disk,
      kind: value.kind ?? "custom",
      memory: value.memory,
    };
  },
};
