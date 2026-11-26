// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AutoSuspendInput, AutoSuspendInputSerializer } from "./autoSuspendInput.js";
import { type PartitionInput, PartitionInputSerializer } from "./partitionInput.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";

export interface PatchComputeDockCrdRequestBody {
  autoSuspend?: AutoSuspendInput | null | undefined;
  /** Optional description (DB-only, not stored in CRD). */
  description?: string | null | undefined;
  /** Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is. */
  enabled?: boolean | null | undefined;
  /** Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is. */
  homeSize?: string | null | undefined;
  /**
   * Replace the partition set (full replace). `None` leaves it as-is; an
   * empty array is rejected — a dock must keep at least one partition.
   *
   * Note: dropping a name does NOT delete its NodeSet — the compute nodes
   * keep running (and billing) until the operator prunes the now-
   * unreferenced NodeSet on its own schedule. The response's
   * `orphaned_partitions` lists every name this call dropped so the caller
   * never mistakes "removed from spec" for "torn down".
   */
  partitions?: PartitionInput[] | null | undefined;
  /** User-defined tags (DB-only, not stored in CRD). */
  tags?: string[] | null | undefined;
  /** Replace the Slinky image tag. `None` leaves it as-is. */
  version?: string | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `PatchComputeDockCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchComputeDockCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchComputeDockCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "auto_suspend",
        "description",
        "enabled",
        "home_size",
        "partitions",
        "tags",
        "version",
        "volume_backup",
      ]),
      autoSuspend:
        json["auto_suspend"] != null
          ? AutoSuspendInputSerializer.parse(
              json["auto_suspend"],
              decodePath(path, "auto_suspend")
            )
          : json["auto_suspend"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      homeSize:
        json["home_size"] != null
          ? decodeString(json["home_size"], path, "home_size")
          : json["home_size"],
      partitions:
        json["partitions"] != null
          ? decodeList(
              json["partitions"],
              path,
              "partitions",
              (item: any, p: string, i: number) =>
                PartitionInputSerializer.parse(item, decodePath(p, i))
            )
          : json["partitions"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: PatchComputeDockCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "autoSuspend",
        "description",
        "enabled",
        "homeSize",
        "partitions",
        "tags",
        "version",
        "volumeBackup",
      ]),
      auto_suspend:
        value.autoSuspend != null
          ? AutoSuspendInputSerializer.serialize(value.autoSuspend)
          : value.autoSuspend,
      description: value.description,
      enabled: value.enabled,
      home_size: value.homeSize,
      partitions:
        value.partitions != null
          ? value.partitions.map((item: any) => PartitionInputSerializer.serialize(item))
          : value.partitions,
      tags: value.tags,
      version: value.version,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
