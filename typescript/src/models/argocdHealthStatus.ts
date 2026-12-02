// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdHealthStatus = {
  Healthy: "healthy",
  Progressing: "progressing",
  Degraded: "degraded",
  Suspended: "suspended",
  Missing: "missing",
  Unknown: "unknown",
} as const;
export type ArgocdHealthStatus =
  (typeof ArgocdHealthStatus)[keyof typeof ArgocdHealthStatus];

/** Converts `ArgocdHealthStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdHealthStatusSerializer = {
  parse(json: any, path = "$"): ArgocdHealthStatus {
    return decodeString(json, path) as ArgocdHealthStatus;
  },

  serialize(value: ArgocdHealthStatus | (string & {})): any {
    return value;
  },
};
