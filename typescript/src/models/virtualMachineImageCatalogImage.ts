// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type VmImageKind, VmImageKindSerializer } from "./vmImageKind.js";
/** One image a tenant may boot. */
export interface VirtualMachineImageCatalogImage {
  /** What the platform team wrote about the image. */
  description: string;
  /** Object key. Sent back as `image_key` when creating the VM. */
  key: string;
  kind?: (VmImageKind | (string & {})) | null | undefined;
}

/** Converts `VirtualMachineImageCatalogImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineImageCatalogImageSerializer = {
  parse(json: any, path = "$"): VirtualMachineImageCatalogImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "key", "kind"]),
      description: decodeString(json["description"], path, "description"),
      key: decodeString(json["key"], path, "key"),
      kind:
        json["kind"] != null
          ? VmImageKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
    };
  },

  serialize(value: VirtualMachineImageCatalogImage): any {
    return {
      ...extraProperties(value, ["description", "key", "kind"]),
      description: value.description,
      key: value.key,
      kind: value.kind != null ? VmImageKindSerializer.serialize(value.kind) : value.kind,
    };
  },
};
