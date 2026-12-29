// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ResourceRequirementsSpec,
  ResourceRequirementsSpecSerializer,
} from "./resourceRequirementsSpec.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface HfKeyValueCacheCrdSpecResponse {
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  image: string;
  maxmemory?: string | null | undefined;
  maxmemoryPolicy?: string | null | undefined;
  /**
   * Whether port forwarding (`spec.portForward`) is on for this cache: principals holding
   * `hf_key_value_cache:port_forward` on it can open a tunnel to its port. Tunnels open only
   * while the platform's rules allow them too (`port_forward_allowed`). Absent reads as off.
   */
  portForward?: boolean | undefined;
  /**
   * Whether the platform allows port forwarding for this cache's
   * organization: the effective `key_value_caches_port_forward` security
   * rule, which folds in the platform-wide `port_forward` rule and the
   * availability. Off means a platform administrator must allow it before
   * the owner's flag (`port_forward`) can take effect. Read-only, never
   * accepted as input.
   */
  portForwardAllowed?: boolean | undefined;
  resources?: ResourceRequirementsSpec | null | undefined;
}

/** Converts `HfKeyValueCacheCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfKeyValueCacheCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): HfKeyValueCacheCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "egress_status",
        "image",
        "maxmemory",
        "maxmemory_policy",
        "port_forward",
        "port_forward_allowed",
        "resources",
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
      image: decodeString(json["image"], path, "image"),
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
          : undefined,
      portForwardAllowed:
        json["port_forward_allowed"] != null
          ? decodeBoolean(json["port_forward_allowed"], path, "port_forward_allowed")
          : undefined,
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
      ...extraProperties(value, [
        "egress",
        "egressStatus",
        "image",
        "maxmemory",
        "maxmemoryPolicy",
        "portForward",
        "portForwardAllowed",
        "resources",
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
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      port_forward: value.portForward,
      port_forward_allowed: value.portForwardAllowed,
      resources:
        value.resources != null
          ? ResourceRequirementsSpecSerializer.serialize(value.resources)
          : value.resources,
    };
  },
};
