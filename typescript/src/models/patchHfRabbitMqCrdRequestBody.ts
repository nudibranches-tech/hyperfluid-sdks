// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RabbitMqPlugin, RabbitMqPluginSerializer } from "./rabbitMqPlugin.js";
import {
  type ResourceRequirementsSpec,
  ResourceRequirementsSpecSerializer,
} from "./resourceRequirementsSpec.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface PatchHfRabbitMqCrdRequestBody {
  /** Optional description. */
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /** RabbitMQ container image. */
  image?: string | null | undefined;
  /** Plugins to enable, from the fixed allowlist. Replaces the current list. */
  plugins?: RabbitMqPlugin[] | null | undefined;
  /**
   * Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster
   * cannot be scaled down, and a lower value is rejected with a 400.
   */
  replicas?: number | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
  /**
   * Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is
   * rejected with a 400.
   */
  storage?: string | null | undefined;
  /** User-defined tags. */
  tags?: string[] | null | undefined;
}

/** Converts `PatchHfRabbitMqCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHfRabbitMqCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchHfRabbitMqCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "egress",
        "image",
        "plugins",
        "replicas",
        "resources",
        "storage",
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
      plugins:
        json["plugins"] != null
          ? decodeList(
              json["plugins"],
              path,
              "plugins",
              (item: any, p: string, i: number) =>
                RabbitMqPluginSerializer.parse(item, decodePath(p, i))
            )
          : json["plugins"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      resources:
        json["resources"] != null
          ? ResourceRequirementsSpecSerializer.parse(
              json["resources"],
              decodePath(path, "resources")
            )
          : json["resources"],
      storage:
        json["storage"] != null
          ? decodeString(json["storage"], path, "storage")
          : json["storage"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchHfRabbitMqCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "egress",
        "image",
        "plugins",
        "replicas",
        "resources",
        "storage",
        "tags",
      ]),
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      image: value.image,
      plugins:
        value.plugins != null
          ? value.plugins.map((item: any) => RabbitMqPluginSerializer.serialize(item))
          : value.plugins,
      replicas: value.replicas,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      storage: value.storage,
      tags: value.tags,
    };
  },
};
