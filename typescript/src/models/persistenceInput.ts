// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One persistent volume attached to the container.
 *
 * Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
 * PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
 * PVCs are always `ReadWriteOnce`; `size` and `storageClass` are immutable
 * after creation (volume expansion is out of scope for v1).
 */
export interface PersistenceInput {
  /** Absolute filesystem path inside the container, e.g. `/data`. */
  mountPath: string;
  /**
   * Logical name within the `ContainerApp`. Must be a DNS-1123 label
   * fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
   * or end with a hyphen).
   */
  name: string;
  /** K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`. */
  size: string;
  /** StorageClass name. When omitted, the cluster default is used. */
  storageClass?: string | null | undefined;
}

/** Converts `PersistenceInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceInputSerializer = {
  parse(json: any): PersistenceInput {
    return {
      ...extraProperties(json, ["mount_path", "name", "size", "storage_class"]),
      mountPath: json["mount_path"],
      name: json["name"],
      size: json["size"],
      storageClass: json["storage_class"],
    };
  },

  serialize(value: PersistenceInput): any {
    return {
      ...extraProperties(value, ["mountPath", "name", "size", "storageClass"]),
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
    };
  },
};
