// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodeString } from "../decode.js";
/** One persistent volume of a container app with its current fill. */
export interface ContainerAppVolumeUsageDto {
  /**
   * The filesystem's capacity in bytes — a little under `size`, the
   * filesystem keeps its own overhead. `null` without a recent sample.
   */
  capacityBytes?: number | null | undefined;
  /** The `PersistentVolumeClaim` backing it (`<app>-<name>`). */
  claimName: string;
  /** Absolute mount path inside the container. */
  mountPath: string;
  /** `spec.persistence[*].name` — the volume's logical name within the app. */
  name: string;
  /** Requested size, the K8s quantity the app was created with (e.g. `10Gi`). */
  size: string;
  /**
   * StorageClass the claim was provisioned from; `null` when the cluster
   * default applies.
   */
  storageClass?: string | null | undefined;
  /** `used / capacity` in percent; `null` when either side is unknown. */
  usagePercent?: number | null | undefined;
  /**
   * Bytes in use on the volume's filesystem. `null` without a recent
   * sample — the kubelet only reports a volume while a pod has it mounted.
   */
  usedBytes?: number | null | undefined;
}

/** Converts `ContainerAppVolumeUsageDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppVolumeUsageDtoSerializer = {
  parse(json: any, path = "$"): ContainerAppVolumeUsageDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capacity_bytes",
        "claim_name",
        "mount_path",
        "name",
        "size",
        "storage_class",
        "usage_percent",
        "used_bytes",
      ]),
      capacityBytes:
        json["capacity_bytes"] != null
          ? decodeInteger(json["capacity_bytes"], path, "capacity_bytes")
          : json["capacity_bytes"],
      claimName: decodeString(json["claim_name"], path, "claim_name"),
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
      usagePercent:
        json["usage_percent"] != null
          ? decodeNumber(json["usage_percent"], path, "usage_percent")
          : json["usage_percent"],
      usedBytes:
        json["used_bytes"] != null
          ? decodeInteger(json["used_bytes"], path, "used_bytes")
          : json["used_bytes"],
    };
  },

  serialize(value: ContainerAppVolumeUsageDto): any {
    return {
      ...extraProperties(value, [
        "capacityBytes",
        "claimName",
        "mountPath",
        "name",
        "size",
        "storageClass",
        "usagePercent",
        "usedBytes",
      ]),
      capacity_bytes: value.capacityBytes,
      claim_name: value.claimName,
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
      usage_percent: value.usagePercent,
      used_bytes: value.usedBytes,
    };
  },
};
