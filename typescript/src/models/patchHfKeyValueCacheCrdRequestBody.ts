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
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface PatchHfKeyValueCacheCrdRequestBody {
  /** Optional description. */
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /** Valkey container image. */
  image?: string | null | undefined;
  /** Valkey maxmemory setting. */
  maxmemory?: string | null | undefined;
  /** Valkey eviction policy. */
  maxmemoryPolicy?: string | null | undefined;
  /**
   * Port forwarding. `v` sets `spec.portForward` to `v`
   * (`false` is written, not dropped); absent leaves it as it is. `true` is
   * refused with 403 `PORT_FORWARD_DISABLED` while the platform
   * administrator keeps the `key_value_caches_port_forward` rule off.
   */
  portForward?: boolean | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
  /** User-defined tags. */
  tags?: string[] | null | undefined;
}

/** Converts `PatchHfKeyValueCacheCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHfKeyValueCacheCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchHfKeyValueCacheCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "egress",
        "image",
        "maxmemory",
        "maxmemory_policy",
        "port_forward",
        "resources",
        "tags",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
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
          : json["tags"],
    };
  },

  serialize(value: PatchHfKeyValueCacheCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "egress",
        "image",
        "maxmemory",
        "maxmemoryPolicy",
        "portForward",
        "resources",
        "tags",
      ]),
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      port_forward: value.portForward,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      tags: value.tags,
    };
  },
};
