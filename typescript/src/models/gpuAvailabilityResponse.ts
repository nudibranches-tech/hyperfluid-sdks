// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/**
 * What the deploy surface needs to decide whether to offer the form at all,
 * and how big a GPU count it may offer (#3710).
 */
export interface GpuAvailabilityResponse {
  /** Effective `max_gpus` for the org; `-1` = unlimited. */
  budget: number;
  /** `budget - held`, floored at 0; `-1` when unlimited. */
  budgetRemaining: number;
  /**
   * `model_serving_enabled` for this org (deployment flag AND entitlement).
   * `false` → the surface explains custom models are not enabled here.
   */
  entitled: boolean;
  /** Allocatable GPUs across the whole fleet, cordoned nodes included. */
  fleetAllocatable: number;
  /** Free GPUs on SCHEDULABLE cluster nodes. */
  fleetFree: number;
  /**
   * Allocatable GPUs on schedulable nodes — the denominator behind
   * "0 of 4 available".
   */
  fleetSchedulableAllocatable: number;
  /** GPUs the org currently holds across every workload kind. */
  held: number;
  /**
   * The largest GPU count that could be satisfied right now:
   * `min(budget_remaining, fleet_free)`. The dialog must never offer more.
   */
  maxGrantable: number;
}

/** Converts `GpuAvailabilityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpuAvailabilityResponseSerializer = {
  parse(json: any, path = "$"): GpuAvailabilityResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "budget_remaining",
        "entitled",
        "fleet_allocatable",
        "fleet_free",
        "fleet_schedulable_allocatable",
        "held",
        "max_grantable",
      ]),
      budget: decodeInteger(json["budget"], path, "budget"),
      budgetRemaining: decodeInteger(json["budget_remaining"], path, "budget_remaining"),
      entitled: decodeBoolean(json["entitled"], path, "entitled"),
      fleetAllocatable: decodeInteger(
        json["fleet_allocatable"],
        path,
        "fleet_allocatable"
      ),
      fleetFree: decodeInteger(json["fleet_free"], path, "fleet_free"),
      fleetSchedulableAllocatable: decodeInteger(
        json["fleet_schedulable_allocatable"],
        path,
        "fleet_schedulable_allocatable"
      ),
      held: decodeInteger(json["held"], path, "held"),
      maxGrantable: decodeInteger(json["max_grantable"], path, "max_grantable"),
    };
  },

  serialize(value: GpuAvailabilityResponse): any {
    return {
      ...extraProperties(value, [
        "budget",
        "budgetRemaining",
        "entitled",
        "fleetAllocatable",
        "fleetFree",
        "fleetSchedulableAllocatable",
        "held",
        "maxGrantable",
      ]),
      budget: value.budget,
      budget_remaining: value.budgetRemaining,
      entitled: value.entitled,
      fleet_allocatable: value.fleetAllocatable,
      fleet_free: value.fleetFree,
      fleet_schedulable_allocatable: value.fleetSchedulableAllocatable,
      held: value.held,
      max_grantable: value.maxGrantable,
    };
  },
};
