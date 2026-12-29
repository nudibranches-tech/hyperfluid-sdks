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
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface HfRabbitMqCrdSpecResponse {
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  /**
   * The image the broker runs: the platform's image, or the pinned `spec.image` until the broker
   * has started. Absent before that when no image is pinned.
   */
  image?: string | null | undefined;
  plugins: (RabbitMqPlugin | (string & {}))[];
  /** Nodes that are ready. */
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
        "egress",
        "egress_status",
        "image",
        "plugins",
        "ready_replicas",
        "replicas",
        "resources",
        "storage",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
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
        "egress",
        "egressStatus",
        "image",
        "plugins",
        "readyReplicas",
        "replicas",
        "resources",
        "storage",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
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
