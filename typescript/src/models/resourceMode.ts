// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Governs what happens with the CPU rightsizing recommendation (#3635)
 * computed for this app every 6h from its measured p95 CPU usage.
 *
 * This is a display/action policy read by the console — the operator never
 * reads it, and it changes nothing about what gets rendered into the
 * Deployment. `workload.resources` (request/limit/entitlement) remains the
 * only spec the scheduler and the operator act on.
 *
 * - `Manual` — the recommendation is measured (see
 *   `container_app_rightsizing_recommendations`) but never surfaced.
 * - `Advisory` (default) — the console shows a banner with the measured
 *   value and, for an under-sized app, a one-click path to the next tier;
 *   the customer decides whether to apply it.
 * - `Managed` — reserved for #3637 (the platform applies the
 *   recommendation automatically). Not implemented yet: the console
 *   currently treats `Managed` the same as `Manual` (no surface) rather
 *   than pretending to manage something no job acts on.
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
