// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PersistenceAccess,
  PersistenceAccessSerializer,
} from "./persistenceAccess.js";
/**
 * One persistent volume attached to the container.
 *
 * Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
 * PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
 * `size`, `storageClass` and `access` are immutable after creation (volume
 * expansion is out of scope for v1).
 */
export interface PersistenceInput {
  access?: PersistenceAccess | null | undefined;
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
  parse(json: any, path = "$"): PersistenceInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "mount_path", "name", "size", "storage_class"]),
      access:
        json["access"] != null
          ? PersistenceAccessSerializer.parse(json["access"], decodePath(path, "access"))
          : json["access"],
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
    };
  },

  serialize(value: PersistenceInput): any {
    return {
      ...extraProperties(value, ["access", "mountPath", "name", "size", "storageClass"]),
      access:
        value.access != null
          ? PersistenceAccessSerializer.serialize(value.access)
          : value.access,
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
    };
  },
};
