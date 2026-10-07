// this file is @generated
import { extraProperties } from "../json.js";
/** One persistent volume attached to the container, as returned to the UI. */
export interface PersistenceResponse {
  mountPath: string;
  name: string;
  size: string;
  storageClass?: string | null | undefined;
}

/** Converts `PersistenceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceResponseSerializer = {
  parse(json: any): PersistenceResponse {
    return {
      ...extraProperties(json, ["mount_path", "name", "size", "storage_class"]),
      mountPath: json["mount_path"],
      name: json["name"],
      size: json["size"],
      storageClass: json["storage_class"],
    };
  },

  serialize(value: PersistenceResponse): any {
    return {
      ...extraProperties(value, ["mountPath", "name", "size", "storageClass"]),
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
    };
  },
};
