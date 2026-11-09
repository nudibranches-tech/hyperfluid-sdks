// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PersistenceAccess,
  PersistenceAccessSerializer,
} from "./persistenceAccess.js";
/** One persistent volume attached to the container, as returned to the UI. */
export interface PersistenceResponse {
  access: PersistenceAccess | (string & {});
  mountPath: string;
  name: string;
  size: string;
  storageClass?: string | null | undefined;
}

/** Converts `PersistenceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceResponseSerializer = {
  parse(json: any, path = "$"): PersistenceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "mount_path", "name", "size", "storage_class"]),
      access: PersistenceAccessSerializer.parse(
        json["access"],
        decodePath(path, "access")
      ),
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
    };
  },

  serialize(value: PersistenceResponse): any {
    return {
      ...extraProperties(value, ["access", "mountPath", "name", "size", "storageClass"]),
      access: PersistenceAccessSerializer.serialize(value.access),
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
      storage_class: value.storageClass,
    };
  },
};
