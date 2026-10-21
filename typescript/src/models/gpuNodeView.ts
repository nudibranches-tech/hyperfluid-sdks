// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type GpuConsumerView, GpuConsumerViewSerializer } from "./gpuConsumerView.js";
/** One GPU node's inventory + allocation, projected from `GpuNode.status`. */
export interface GpuNodeView {
  /** Allocatable GPUs (`Node.status.allocatable[key]`). */
  allocatable: number;
  /** GPUs claimed by scheduled workloads on this node. */
  allocated: number;
  /** Total GPUs on the node (`Node.status.capacity[key]`). */
  capacity: number;
  /**
   * Workloads consuming GPUs on this node, tenancy-redacted (see
   * [`GpuConsumerView`]).
   */
  consumers: GpuConsumerView[];
  /** Free GPUs (`allocatable − allocated`). */
  free: number;
  /** GPU extended-resource key, e.g. "amd.com/gpu". */
  gpuResourceKey: string;
  /** When the operator last observed this node (RFC3339). */
  lastObserved?: string | null | undefined;
  /** Node name (== `GpuNode` CR name). */
  nodeName: string;
  /** GPU product model (from the `*.product-name` label). */
  productName?: string | null | undefined;
  /** Node Ready & not cordoned / NoSchedule-tainted. */
  schedulable: boolean;
  /** Node taints, e.g. ["chimera-hdi=true:NoSchedule"]. */
  taints: string[];
  /** Vendor: "amd" | "nvidia". */
  vendor?: string | null | undefined;
  /** Per-device VRAM (from the `*.vram` label). */
  vramPerDevice?: string | null | undefined;
}

/** Converts `GpuNodeView` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpuNodeViewSerializer = {
  parse(json: any, path = "$"): GpuNodeView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allocatable",
        "allocated",
        "capacity",
        "consumers",
        "free",
        "gpu_resource_key",
        "last_observed",
        "node_name",
        "product_name",
        "schedulable",
        "taints",
        "vendor",
        "vram_per_device",
      ]),
      allocatable: decodeInteger(json["allocatable"], path, "allocatable"),
      allocated: decodeInteger(json["allocated"], path, "allocated"),
      capacity: decodeInteger(json["capacity"], path, "capacity"),
      consumers: decodeList(
        json["consumers"],
        path,
        "consumers",
        (item: any, p: string, i: number) =>
          GpuConsumerViewSerializer.parse(item, decodePath(p, i))
      ),
      free: decodeInteger(json["free"], path, "free"),
      gpuResourceKey: decodeString(json["gpu_resource_key"], path, "gpu_resource_key"),
      lastObserved:
        json["last_observed"] != null
          ? decodeString(json["last_observed"], path, "last_observed")
          : json["last_observed"],
      nodeName: decodeString(json["node_name"], path, "node_name"),
      productName:
        json["product_name"] != null
          ? decodeString(json["product_name"], path, "product_name")
          : json["product_name"],
      schedulable: decodeBoolean(json["schedulable"], path, "schedulable"),
      taints: decodeList(
        json["taints"],
        path,
        "taints",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      vendor:
        json["vendor"] != null
          ? decodeString(json["vendor"], path, "vendor")
          : json["vendor"],
      vramPerDevice:
        json["vram_per_device"] != null
          ? decodeString(json["vram_per_device"], path, "vram_per_device")
          : json["vram_per_device"],
    };
  },

  serialize(value: GpuNodeView): any {
    return {
      ...extraProperties(value, [
        "allocatable",
        "allocated",
        "capacity",
        "consumers",
        "free",
        "gpuResourceKey",
        "lastObserved",
        "nodeName",
        "productName",
        "schedulable",
        "taints",
        "vendor",
        "vramPerDevice",
      ]),
      allocatable: value.allocatable,
      allocated: value.allocated,
      capacity: value.capacity,
      consumers: value.consumers.map((item: any) =>
        GpuConsumerViewSerializer.serialize(item)
      ),
      free: value.free,
      gpu_resource_key: value.gpuResourceKey,
      last_observed: value.lastObserved,
      node_name: value.nodeName,
      product_name: value.productName,
      schedulable: value.schedulable,
      taints: value.taints,
      vendor: value.vendor,
      vram_per_device: value.vramPerDevice,
    };
  },
};
