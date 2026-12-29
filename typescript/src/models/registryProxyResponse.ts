// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MirrorStateResponse,
  MirrorStateResponseSerializer,
} from "./mirrorStateResponse.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface RegistryProxyResponse {
  credentialsSecret?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  /** Why the proxy is not ready, or its last status message. */
  message?: string | null | undefined;
  mirror?: MirrorStateResponse | null | undefined;
  /** The upstream slug, the key of every proxy route. */
  name: string;
  outboundProxyUrl?: string | null | undefined;
  /**
   * The reference prefix clients pull through, once the proxy is ready:
   * `<org>.rg.<base>/<harbor>/proxy-<name>/`.
   */
  pullPrefix?: string | null | undefined;
  ready: boolean;
  /** Host the upstream's images are named with (`docker.io`), once the proxy is ready. */
  referenceHost?: string | null | undefined;
  remoteUrl: string;
}

/** Converts `RegistryProxyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProxyResponseSerializer = {
  parse(json: any, path = "$"): RegistryProxyResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "credentials_secret",
        "egress",
        "egress_status",
        "message",
        "mirror",
        "name",
        "outbound_proxy_url",
        "pull_prefix",
        "ready",
        "reference_host",
        "remote_url",
      ]),
      credentialsSecret:
        json["credentials_secret"] != null
          ? decodeString(json["credentials_secret"], path, "credentials_secret")
          : json["credentials_secret"],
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
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      mirror:
        json["mirror"] != null
          ? MirrorStateResponseSerializer.parse(
              json["mirror"],
              decodePath(path, "mirror")
            )
          : json["mirror"],
      name: decodeString(json["name"], path, "name"),
      outboundProxyUrl:
        json["outbound_proxy_url"] != null
          ? decodeString(json["outbound_proxy_url"], path, "outbound_proxy_url")
          : json["outbound_proxy_url"],
      pullPrefix:
        json["pull_prefix"] != null
          ? decodeString(json["pull_prefix"], path, "pull_prefix")
          : json["pull_prefix"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      referenceHost:
        json["reference_host"] != null
          ? decodeString(json["reference_host"], path, "reference_host")
          : json["reference_host"],
      remoteUrl: decodeString(json["remote_url"], path, "remote_url"),
    };
  },

  serialize(value: RegistryProxyResponse): any {
    return {
      ...extraProperties(value, [
        "credentialsSecret",
        "egress",
        "egressStatus",
        "message",
        "mirror",
        "name",
        "outboundProxyUrl",
        "pullPrefix",
        "ready",
        "referenceHost",
        "remoteUrl",
      ]),
      credentials_secret: value.credentialsSecret,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      message: value.message,
      mirror:
        value.mirror != null
          ? MirrorStateResponseSerializer.serialize(value.mirror)
          : value.mirror,
      name: value.name,
      outbound_proxy_url: value.outboundProxyUrl,
      pull_prefix: value.pullPrefix,
      ready: value.ready,
      reference_host: value.referenceHost,
      remote_url: value.remoteUrl,
    };
  },
};
