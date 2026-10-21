// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineImageCatalogImage,
  VirtualMachineImageCatalogImageSerializer,
} from "./virtualMachineImageCatalogImage.js";
/**
 * An image source and the images it offers.
 *
 * Carries no endpoint, bucket or credential: where the platform keeps its
 * images is not a tenant's business.
 */
export interface VirtualMachineImageCatalogSource {
  images: VirtualMachineImageCatalogImage[];
  /** Sent back as `image_source_ref` when creating the VM. */
  name: string;
}

/** Converts `VirtualMachineImageCatalogSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineImageCatalogSourceSerializer = {
  parse(json: any, path = "$"): VirtualMachineImageCatalogSource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["images", "name"]),
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          VirtualMachineImageCatalogImageSerializer.parse(item, decodePath(p, i))
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: VirtualMachineImageCatalogSource): any {
    return {
      ...extraProperties(value, ["images", "name"]),
      images: value.images.map((item: any) =>
        VirtualMachineImageCatalogImageSerializer.serialize(item)
      ),
      name: value.name,
    };
  },
};
