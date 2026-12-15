// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface Persistence {
  mountPath: string;
  name: string;
  size: string;
}

/** Converts `Persistence` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceSerializer = {
  parse(json: any, path = "$"): Persistence {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mount_path", "name", "size"]),
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
    };
  },

  serialize(value: Persistence): any {
    return {
      ...extraProperties(value, ["mountPath", "name", "size"]),
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
    };
  },
};
