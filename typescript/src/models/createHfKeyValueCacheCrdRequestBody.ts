// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  /**
   * Port forwarding (ADR-0062): `true` lets principals holding
   * `hf_key_value_cache:port_forward` on this cache open tunnels to its
   * port with `hfctl port-forward cache/<name> 6379`. Omit, or `false`, to
   * keep it off (it is never defaulted). `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform administrator keeps the
   * `key_value_caches_port_forward` rule off.
   */
  portForward?: boolean | null | undefined;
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
        "port_forward",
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
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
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
        "portForward",
        "resources",
        "tags",
      ]),
      description: value.description,
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      name: value.name,
      port_forward: value.portForward,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      tags: value.tags,
    };
  },
};
