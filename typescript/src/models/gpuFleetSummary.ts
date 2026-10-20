// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): GpuFleetSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allocated",
        "free",
        "node_count",
        "product_models",
        "schedulable_count",
        "total",
      ]),
      allocated: decodeInteger(json["allocated"], path, "allocated"),
      free: decodeInteger(json["free"], path, "free"),
      nodeCount: decodeInteger(json["node_count"], path, "node_count"),
      productModels: decodeList(
        json["product_models"],
        path,
        "product_models",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      schedulableCount: decodeInteger(
        json["schedulable_count"],
        path,
        "schedulable_count"
      ),
      total: decodeInteger(json["total"], path, "total"),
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
