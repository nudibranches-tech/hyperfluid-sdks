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

export interface HfRabbitMqCrdSpecResponse {
  /**
   * The image the broker runs: the operator's resolved image once it has
   * reconciled, otherwise the pinned `spec.image`. Absent only before the
   * first reconcile of a broker that pins none.
   */
  image?: string | null | undefined;
  plugins: (RabbitMqPlugin | (string & {}))[];
  /** Nodes that are ready, from the CR status. */
  readyReplicas?: number | null | undefined;
  /** Pinned node count; absent when the broker tracks the platform default. */
  replicas?: number | null | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
  /** Pinned volume size; absent when the broker tracks the platform default. */
  storage?: string | null | undefined;
}

/** Converts `HfRabbitMqCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfRabbitMqCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): HfRabbitMqCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "image",
        "plugins",
        "ready_replicas",
        "replicas",
        "resources",
        "storage",
      ]),
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      plugins: decodeList(
        json["plugins"],
        path,
        "plugins",
        (item: any, p: string, i: number) =>
          RabbitMqPluginSerializer.parse(item, decodePath(p, i))
      ),
      readyReplicas:
        json["ready_replicas"] != null
          ? decodeInteger(json["ready_replicas"], path, "ready_replicas")
          : json["ready_replicas"],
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
    };
  },

  serialize(value: HfRabbitMqCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "image",
        "plugins",
        "readyReplicas",
        "replicas",
        "resources",
        "storage",
      ]),
      image: value.image,
      plugins: value.plugins.map((item: any) => RabbitMqPluginSerializer.serialize(item)),
      ready_replicas: value.readyReplicas,
      replicas: value.replicas,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
      storage: value.storage,
    };
  },
};
