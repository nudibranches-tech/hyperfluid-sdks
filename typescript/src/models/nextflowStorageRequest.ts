// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
 * to the platform defaults.
 */
export interface NextflowStorageRequest {
  /**
   * Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
   * May grow; a PATCH that would shrink it is refused with a 400.
   */
  size?: string | null | undefined;
  /**
   * `ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
   * change it away from an already-set value is refused with a 400.
   */
  storageClassName?: string | null | undefined;
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends?product=NextflowWork`) for the
   * work volume, which needs `ReadWriteMany`. Omitted, the platform
   * resolves the default at reconcile time and nothing is stored. Mutually
   * exclusive with `storage_class_name`; `403` when the backend is not
   * granted to the environment, `422` when it is not ready or is not
   * `ReadWriteMany`. Never returned: reads show the effective backend.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `NextflowStorageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowStorageRequestSerializer = {
  parse(json: any, path = "$"): NextflowStorageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["size", "storage_class_name", "volume_backend"]),
      size:
        json["size"] != null ? decodeString(json["size"], path, "size") : json["size"],
      storageClassName:
        json["storage_class_name"] != null
          ? decodeString(json["storage_class_name"], path, "storage_class_name")
          : json["storage_class_name"],
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: NextflowStorageRequest): any {
    return {
      ...extraProperties(value, ["size", "storageClassName", "volumeBackend"]),
      size: value.size,
      storage_class_name: value.storageClassName,
      volume_backend: value.volumeBackend,
    };
  },
};
