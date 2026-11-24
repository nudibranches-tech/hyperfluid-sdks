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
  /**
   * A restore point (`GET /volume-backups`) of an app's volume to create this volume from.
   * The restore is started before the app and holds the volume until it is done, so the app
   * starts on the restored data. Needs `volume_backup:restore`; `400` when the volume is
   * smaller than the point (`restore_size_bytes`) or `perReplica`, `409` when the point is
   * not complete. Not stored in the app.
   */
  restoreFrom?: string | null | undefined;
  /** K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`. */
  size: string;
  /**
   * StorageClass name. When omitted, the cluster default is used. Under
   * the `Enforced` volume catalogue the class must belong to a backend
   * granted to the environment (else 422); prefer `volume_backend`.
   * Mutually exclusive with `volume_backend`.
   */
  storageClass?: string | null | undefined;
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends`) to place the volume on.
   * Omitted, the platform resolves the default at reconcile time and
   * nothing is stored. Mutually exclusive with `storage_class`; `403` when
   * the backend is not granted to the environment, `422` when it is not
   * ready or does not serve this volume's access mode.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `PersistenceInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceInputSerializer = {
  parse(json: any, path = "$"): PersistenceInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "mount_path",
        "name",
        "restore_from",
        "size",
        "storage_class",
        "volume_backend",
      ]),
      access:
        json["access"] != null
          ? PersistenceAccessSerializer.parse(json["access"], decodePath(path, "access"))
          : json["access"],
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      restoreFrom:
        json["restore_from"] != null
          ? decodeString(json["restore_from"], path, "restore_from")
          : json["restore_from"],
      size: decodeString(json["size"], path, "size"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: PersistenceInput): any {
    return {
      ...extraProperties(value, [
        "access",
        "mountPath",
        "name",
        "restoreFrom",
        "size",
        "storageClass",
        "volumeBackend",
      ]),
      access:
        value.access != null
          ? PersistenceAccessSerializer.serialize(value.access)
          : value.access,
      mount_path: value.mountPath,
      name: value.name,
      restore_from: value.restoreFrom,
      size: value.size,
      storage_class: value.storageClass,
      volume_backend: value.volumeBackend,
    };
  },
};
