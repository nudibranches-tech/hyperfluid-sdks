// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";
import {
  type VolumeBackupCoverageResponse,
  VolumeBackupCoverageResponseSerializer,
} from "./volumeBackupCoverageResponse.js";
/** One persistent volume of a container app with its current fill. */
export interface ContainerAppVolumeUsageDto {
  backup?: VolumeBackupCoverageResponse | null | undefined;
  /**
   * The filesystem's capacity in bytes — a little under `size`, the
   * filesystem keeps its own overhead. `null` without a recent sample.
   */
  capacityBytes?: number | null | undefined;
  /** The `PersistentVolumeClaim` backing it (`<app>-<name>`). */
  claimName: string;
  /**
   * The class the volume is actually on: the class the operator recorded
   * for it (`status.volumes`), else the cluster default's name when the
   * volume took it, else `storage_class`. `null` when none is known.
   */
  effectiveStorageClass?: string | null | undefined;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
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
  /**
   * The `VolumeBackend` `effective_storage_class` belongs to, when the
   * platform's volume catalogue links it. `null` when the class is not
   * linked to a backend.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `ContainerAppVolumeUsageDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppVolumeUsageDtoSerializer = {
  parse(json: any, path = "$"): ContainerAppVolumeUsageDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup",
        "capacity_bytes",
        "claim_name",
        "effective_storage_class",
        "effective_volume_backend",
        "mount_path",
        "name",
        "size",
        "storage_class",
        "usage_percent",
        "used_bytes",
        "volume_backend",
      ]),
      backup:
        json["backup"] != null
          ? VolumeBackupCoverageResponseSerializer.parse(
              json["backup"],
              decodePath(path, "backup")
            )
          : json["backup"],
      capacityBytes:
        json["capacity_bytes"] != null
          ? decodeInteger(json["capacity_bytes"], path, "capacity_bytes")
          : json["capacity_bytes"],
      claimName: decodeString(json["claim_name"], path, "claim_name"),
      effectiveStorageClass:
        json["effective_storage_class"] != null
          ? decodeString(json["effective_storage_class"], path, "effective_storage_class")
          : json["effective_storage_class"],
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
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
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: ContainerAppVolumeUsageDto): any {
    return {
      ...extraProperties(value, [
        "backup",
        "capacityBytes",
        "claimName",
        "effectiveStorageClass",
        "effectiveVolumeBackend",
        "mountPath",
        "name",
        "size",
        "storageClass",
        "usagePercent",
        "usedBytes",
        "volumeBackend",
      ]),
      backup:
        value.backup != null
          ? VolumeBackupCoverageResponseSerializer.serialize(value.backup)
          : value.backup,
      capacity_bytes: value.capacityBytes,
      claim_name: value.claimName,
      effective_storage_class: value.effectiveStorageClass,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
      usage_percent: value.usagePercent,
      used_bytes: value.usedBytes,
      volume_backend: value.volumeBackend,
    };
  },
};
