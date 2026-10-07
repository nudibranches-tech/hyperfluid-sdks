// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A GPU consumer on a node. Attribution (workload name, namespace, org) is
 * present only when the caller may see it; otherwise `redacted` is `true` and
 * the identifying fields are `null` — the UI renders "in use by another
 * tenant". The `gpu_count` is always present so allocation totals balance.
 */
export interface GpuConsumerView {
  /** GPUs this consumer holds on the node. */
  gpuCount: number;
  /** Consumer namespace — `null` when redacted. */
  namespace?: string | null | undefined;
  /** Owning organization id — `null` when redacted. */
  organizationId?: string | null | undefined;
  /**
   * Owner kind (InferenceService | ModelServing | DevWorkstation |
   * Deployment | Pod) — `null` when redacted.
   */
  ownerKind?: string | null | undefined;
  /** Owner workload name — `null` when redacted. */
  ownerName?: string | null | undefined;
  /**
   * `true` when this consumer belongs to another tenant and its attribution
   * has been redacted.
   */
  redacted: boolean;
}

/** Converts `GpuConsumerView` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpuConsumerViewSerializer = {
  parse(json: any): GpuConsumerView {
    return {
      ...extraProperties(json, [
        "gpu_count",
        "namespace",
        "organization_id",
        "owner_kind",
        "owner_name",
        "redacted",
      ]),
      gpuCount: json["gpu_count"],
      namespace: json["namespace"],
      organizationId: json["organization_id"],
      ownerKind: json["owner_kind"],
      ownerName: json["owner_name"],
      redacted: json["redacted"],
    };
  },

  serialize(value: GpuConsumerView): any {
    return {
      ...extraProperties(value, [
        "gpuCount",
        "namespace",
        "organizationId",
        "ownerKind",
        "ownerName",
        "redacted",
      ]),
      gpu_count: value.gpuCount,
      namespace: value.namespace,
      organization_id: value.organizationId,
      owner_kind: value.ownerKind,
      owner_name: value.ownerName,
      redacted: value.redacted,
    };
  },
};
