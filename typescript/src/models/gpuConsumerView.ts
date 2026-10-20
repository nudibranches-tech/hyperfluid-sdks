// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): GpuConsumerView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "gpu_count",
        "namespace",
        "organization_id",
        "owner_kind",
        "owner_name",
        "redacted",
      ]),
      gpuCount: decodeInteger(json["gpu_count"], path, "gpu_count"),
      namespace:
        json["namespace"] != null
          ? decodeString(json["namespace"], path, "namespace")
          : json["namespace"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      ownerKind:
        json["owner_kind"] != null
          ? decodeString(json["owner_kind"], path, "owner_kind")
          : json["owner_kind"],
      ownerName:
        json["owner_name"] != null
          ? decodeString(json["owner_name"], path, "owner_name")
          : json["owner_name"],
      redacted: decodeBoolean(json["redacted"], path, "redacted"),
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
