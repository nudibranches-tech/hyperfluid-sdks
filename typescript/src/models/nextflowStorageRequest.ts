// this file is @generated
import { extraProperties } from "../json.js";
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
}

/** Converts `NextflowStorageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowStorageRequestSerializer = {
  parse(json: any): NextflowStorageRequest {
    return {
      ...extraProperties(json, ["size", "storage_class_name"]),
      size: json["size"],
      storageClassName: json["storage_class_name"],
    };
  },

  serialize(value: NextflowStorageRequest): any {
    return {
      ...extraProperties(value, ["size", "storageClassName"]),
      size: value.size,
      storage_class_name: value.storageClassName,
    };
  },
};
