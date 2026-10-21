// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ResourceRequirementsSpec,
  ResourceRequirementsSpecSerializer,
} from "./resourceRequirementsSpec.js";

export interface CreateHfKeyValueCacheCrdRequestBody {
  /** Optional description (DB-only). */
  description?: string | null | undefined;
  /**
   * Valkey container image. Omit to track the platform default, which is
   * resolved at reconcile time — do NOT materialise it here, or the value is
   * persisted into the CRD spec and frozen (see CLAUDE.md).
   */
  image?: string | null | undefined;
  /** Valkey maxmemory setting (e.g. "256mb"). */
  maxmemory?: string | null | undefined;
  /** Valkey eviction policy. */
  maxmemoryPolicy?: string | null | undefined;
  /**
   * Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
   * with a letter or digit, only letters/digits/hyphens in between.
   */
  name: string;
  resources?: ResourceRequirementsSpec | null | undefined;
  /** User-defined tags (DB-only). */
  tags?: string[] | undefined;
}

/** Converts `CreateHfKeyValueCacheCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHfKeyValueCacheCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateHfKeyValueCacheCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "image",
        "maxmemory",
        "maxmemory_policy",
        "name",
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
      name: decodeString(json["name"], path, "name"),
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
          : undefined,
    };
  },

  serialize(value: CreateHfKeyValueCacheCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "image",
        "maxmemory",
        "maxmemoryPolicy",
        "name",
        "resources",
        "tags",
      ]),
      description: value.description,
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      name: value.name,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      tags: value.tags,
    };
  },
};
