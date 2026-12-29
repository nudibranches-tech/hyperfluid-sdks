// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Governs what happens with the CPU rightsizing recommendation
 * computed for this app every 6h from its measured p95 CPU usage.
 */
export const ResourceMode = {
  Manual: "manual",
  Advisory: "advisory",
  Managed: "managed",
} as const;
export type ResourceMode = (typeof ResourceMode)[keyof typeof ResourceMode];

/** Converts `ResourceMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceModeSerializer = {
  parse(json: any, path = "$"): ResourceMode {
    return decodeString(json, path) as ResourceMode;
  },

  serialize(value: ResourceMode | (string & {})): any {
    return value;
  },
};
