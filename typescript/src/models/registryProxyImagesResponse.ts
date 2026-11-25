// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type RegistryProxyImageResponse,
  RegistryProxyImageResponseSerializer,
} from "./registryProxyImageResponse.js";

export interface RegistryProxyImagesResponse {
  images: RegistryProxyImageResponse[];
}

/** Converts `RegistryProxyImagesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProxyImagesResponseSerializer = {
  parse(json: any, path = "$"): RegistryProxyImagesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["images"]),
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          RegistryProxyImageResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RegistryProxyImagesResponse): any {
    return {
      ...extraProperties(value, ["images"]),
      images: value.images.map((item: any) =>
        RegistryProxyImageResponseSerializer.serialize(item)
      ),
    };
  },
};
