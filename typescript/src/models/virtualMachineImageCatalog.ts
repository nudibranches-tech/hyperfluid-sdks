// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type VirtualMachineImageCatalogSource,
  VirtualMachineImageCatalogSourceSerializer,
} from "./virtualMachineImageCatalogSource.js";

export interface VirtualMachineImageCatalog {
  /** Only sources with at least one enabled image. */
  sources: VirtualMachineImageCatalogSource[];
}

/** Converts `VirtualMachineImageCatalog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineImageCatalogSerializer = {
  parse(json: any, path = "$"): VirtualMachineImageCatalog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["sources"]),
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) =>
          VirtualMachineImageCatalogSourceSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VirtualMachineImageCatalog): any {
    return {
      ...extraProperties(value, ["sources"]),
      sources: value.sources.map((item: any) =>
        VirtualMachineImageCatalogSourceSerializer.serialize(item)
      ),
    };
  },
};
