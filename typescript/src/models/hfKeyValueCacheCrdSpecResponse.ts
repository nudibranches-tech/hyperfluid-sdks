// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): HfKeyValueCacheCrdSpecResponse {
    return {
      ...extraProperties(json, ["image", "maxmemory", "maxmemory_policy", "resources"]),
      image: json["image"],
      maxmemory: json["maxmemory"],
      maxmemoryPolicy: json["maxmemory_policy"],
      resources:
        json["resources"] != null
          ? ResourceRequirementsSpecSerializer.parse(json["resources"])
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
