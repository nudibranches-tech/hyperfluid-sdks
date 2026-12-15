// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type FactOrigin, FactOriginSerializer } from "./factOrigin.js";
/** A disk attached to a part. */
export interface ArchVolume {
  /** Whether anything backs it up. Nothing does today: "Backups: none". */
  backedUp: boolean;
  declaredIn: FactOrigin;
  mountPath: string;
  name: string;
  part: string;
  size?: string | null | undefined;
  sizeFrom?: FactOrigin | null | undefined;
}

/** Converts `ArchVolume` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchVolumeSerializer = {
  parse(json: any, path = "$"): ArchVolume {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backed_up",
        "declared_in",
        "mount_path",
        "name",
        "part",
        "size",
        "size_from",
      ]),
      backedUp: decodeBoolean(json["backed_up"], path, "backed_up"),
      declaredIn: FactOriginSerializer.parse(
        json["declared_in"],
        decodePath(path, "declared_in")
      ),
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      part: decodeString(json["part"], path, "part"),
      size:
        json["size"] != null ? decodeString(json["size"], path, "size") : json["size"],
      sizeFrom:
        json["size_from"] != null
          ? FactOriginSerializer.parse(json["size_from"], decodePath(path, "size_from"))
          : json["size_from"],
    };
  },

  serialize(value: ArchVolume): any {
    return {
      ...extraProperties(value, [
        "backedUp",
        "declaredIn",
        "mountPath",
        "name",
        "part",
        "size",
        "sizeFrom",
      ]),
      backed_up: value.backedUp,
      declared_in: FactOriginSerializer.serialize(value.declaredIn),
      mount_path: value.mountPath,
      name: value.name,
      part: value.part,
      size: value.size,
      size_from:
        value.sizeFrom != null
          ? FactOriginSerializer.serialize(value.sizeFrom)
          : value.sizeFrom,
    };
  },
};
