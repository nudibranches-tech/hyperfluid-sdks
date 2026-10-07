// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Fleet-wide GPU aggregates — always visible to any authenticated org member
 * (shared physical infra, ADR-0023 §5).
 */
export interface GpuFleetSummary {
  /** GPUs currently claimed by scheduled workloads (Σ per-node `allocated`). */
  allocated: number;
  /** GPUs free right now (Σ per-node `free`). */
  free: number;
  /** Number of GPU nodes in the fleet. */
  nodeCount: number;
  /**
   * Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"),
   * sorted, deduplicated.
   */
  productModels: string[];
  /** Number of nodes currently schedulable (Ready & not cordoned/tainted). */
  schedulableCount: number;
  /** Total schedulable GPUs across the fleet (Σ per-node `allocatable`). */
  total: number;
}

/** Converts `GpuFleetSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpuFleetSummarySerializer = {
  parse(json: any): GpuFleetSummary {
    return {
      ...extraProperties(json, [
        "allocated",
        "free",
        "node_count",
        "product_models",
        "schedulable_count",
        "total",
      ]),
      allocated: json["allocated"],
      free: json["free"],
      nodeCount: json["node_count"],
      productModels: json["product_models"],
      schedulableCount: json["schedulable_count"],
      total: json["total"],
    };
  },

  serialize(value: GpuFleetSummary): any {
    return {
      ...extraProperties(value, [
        "allocated",
        "free",
        "nodeCount",
        "productModels",
        "schedulableCount",
        "total",
      ]),
      allocated: value.allocated,
      free: value.free,
      node_count: value.nodeCount,
      product_models: value.productModels,
      schedulable_count: value.schedulableCount,
      total: value.total,
    };
  },
};
