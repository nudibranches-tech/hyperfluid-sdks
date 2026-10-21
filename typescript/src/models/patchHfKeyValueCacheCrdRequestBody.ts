// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ResourceRequirementsSpec,
  ResourceRequirementsSpecSerializer,
} from "./resourceRequirementsSpec.js";

export interface PatchHfKeyValueCacheCrdRequestBody {
  /** Optional description (DB-only, not in CRD). */
  description?: string | null | undefined;
  /** Valkey container image. */
  image?: string | null | undefined;
  /** Valkey maxmemory setting. */
  maxmemory?: string | null | undefined;
  /** Valkey eviction policy. */
  maxmemoryPolicy?: string | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
  /** User-defined tags (DB-only, not in CRD). */
  tags?: string[] | null | undefined;
}

/** Converts `PatchHfKeyValueCacheCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHfKeyValueCacheCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchHfKeyValueCacheCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "image",
        "maxmemory",
        "maxmemory_policy",
        "resources",
        "tags",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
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
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchHfKeyValueCacheCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "image",
        "maxmemory",
        "maxmemoryPolicy",
        "resources",
        "tags",
      ]),
      description: value.description,
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      tags: value.tags,
    };
  },
};
