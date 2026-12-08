// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The hardware a PATCH changes; an absent field keeps the spec's value. */
export interface VirtualMachineResourcesPatch {
  /** Whole vCPUs, e.g. `"4"`. */
  cpu?: string | null | undefined;
  /** Root disk size, e.g. `"80Gi"`; never below the size the guest booted with. */
  disk?: string | null | undefined;
  /** Guest memory, e.g. `"8Gi"` (`Ki`, `Mi`, `Gi`, `Ti`). */
  memory?: string | null | undefined;
}

/** Converts `VirtualMachineResourcesPatch` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineResourcesPatchSerializer = {
  parse(json: any, path = "$"): VirtualMachineResourcesPatch {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "disk", "memory"]),
      cpu: json["cpu"] != null ? decodeString(json["cpu"], path, "cpu") : json["cpu"],
      disk:
        json["disk"] != null ? decodeString(json["disk"], path, "disk") : json["disk"],
      memory:
        json["memory"] != null
          ? decodeString(json["memory"], path, "memory")
          : json["memory"],
    };
  },

  serialize(value: VirtualMachineResourcesPatch): any {
    return {
      ...extraProperties(value, ["cpu", "disk", "memory"]),
      cpu: value.cpu,
      disk: value.disk,
      memory: value.memory,
    };
  },
};
