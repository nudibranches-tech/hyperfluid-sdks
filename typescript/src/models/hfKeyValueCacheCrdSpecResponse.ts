// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ResourceRequirementsSpec,
  ResourceRequirementsSpecSerializer,
} from "./resourceRequirementsSpec.js";

export interface HfKeyValueCacheCrdSpecResponse {
  image: string;
  maxmemory?: string | null | undefined;
  maxmemoryPolicy?: string | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
}

/** Converts `HfKeyValueCacheCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfKeyValueCacheCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): HfKeyValueCacheCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["image", "maxmemory", "maxmemory_policy", "resources"]),
      image: decodeString(json["image"], path, "image"),
      maxmemory:
        json["maxmemory"] != null
          ? decodeString(json["maxmemory"], path, "maxmemory")
          : json["maxmemory"],
      maxmemoryPolicy:
        json["maxmemory_policy"] != null
          ? decodeString(json["maxmemory_policy"], path, "maxmemory_policy")
          : json["maxmemory_policy"],
      resources:
        json["resources"] != null
          ? ResourceRequirementsSpecSerializer.parse(
              json["resources"],
              decodePath(path, "resources")
            )
          : json["resources"],
    };
  },

  serialize(value: HfKeyValueCacheCrdSpecResponse): any {
    return {
      ...extraProperties(value, ["image", "maxmemory", "maxmemoryPolicy", "resources"]),
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
    };
  },
};
