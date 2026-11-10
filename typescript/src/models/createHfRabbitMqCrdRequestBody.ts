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

export interface CreateHfRabbitMqCrdRequestBody {
  /** Optional description (DB-only). */
  description?: string | null | undefined;
  /**
   * RabbitMQ container image. Omit to track the platform default, which is
   * resolved at reconcile time. Do NOT materialise it here, or the value is
   * persisted into the CRD spec and frozen (see CLAUDE.md).
   */
  image?: string | null | undefined;
  /**
   * Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
   * with a letter or digit, only letters/digits/hyphens in between.
   */
  name: string;
  /** Optional plugins to enable, from the fixed allowlist. */
  plugins?: RabbitMqPlugin[] | null | undefined;
  /**
   * Number of broker nodes: 1, 3 or 5. Omit to track the platform default,
   * which is resolved at reconcile time (never materialised here).
   */
  replicas?: number | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
  /**
   * Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit
   * to track the platform default.
   */
  storage?: string | null | undefined;
  /** User-defined tags (DB-only). */
  tags?: string[] | undefined;
}

/** Converts `CreateHfRabbitMqCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHfRabbitMqCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateHfRabbitMqCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "image",
        "name",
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
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      name: decodeString(json["name"], path, "name"),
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
          : undefined,
    };
  },

  serialize(value: CreateHfRabbitMqCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "image",
        "name",
        "plugins",
        "replicas",
        "resources",
        "storage",
        "tags",
      ]),
      description: value.description,
      image: value.image,
      name: value.name,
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
