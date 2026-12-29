// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type MirrorBody, MirrorBodySerializer } from "./mirrorBody.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface CreateRegistryProxyRequestBody {
  /**
   * Name of a secret of the organization's secret manager holding the
   * upstream credentials: a `json` secret `{"username": …, "password": …}`.
   * The caller must be allowed to read it, and the upstream must be
   * `https://`. Absent: anonymous pulls.
   */
  credentialsSecret?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  mirror?: MirrorBody | null | undefined;
  /**
   * Slug of the upstream within this registry (`dockerhub`, `ghcr`): the
   * proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32
   * characters, immutable.
   */
  name: string;
  outboundNoProxy?: string | null | undefined;
  /** The site's outbound HTTP proxy, `http(s)://host:port`, no credentials. */
  outboundProxyUrl?: string | null | undefined;
  /** `https://` URL of the upstream registry API (`https://registry-1.docker.io`). */
  remoteUrl: string;
}

/** Converts `CreateRegistryProxyRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRegistryProxyRequestBodySerializer = {
  parse(json: any, path = "$"): CreateRegistryProxyRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "credentials_secret",
        "egress",
        "mirror",
        "name",
        "outbound_no_proxy",
        "outbound_proxy_url",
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
      mirror:
        json["mirror"] != null
          ? MirrorBodySerializer.parse(json["mirror"], decodePath(path, "mirror"))
          : json["mirror"],
      name: decodeString(json["name"], path, "name"),
      outboundNoProxy:
        json["outbound_no_proxy"] != null
          ? decodeString(json["outbound_no_proxy"], path, "outbound_no_proxy")
          : json["outbound_no_proxy"],
      outboundProxyUrl:
        json["outbound_proxy_url"] != null
          ? decodeString(json["outbound_proxy_url"], path, "outbound_proxy_url")
          : json["outbound_proxy_url"],
      remoteUrl: decodeString(json["remote_url"], path, "remote_url"),
    };
  },

  serialize(value: CreateRegistryProxyRequestBody): any {
    return {
      ...extraProperties(value, [
        "credentialsSecret",
        "egress",
        "mirror",
        "name",
        "outboundNoProxy",
        "outboundProxyUrl",
        "remoteUrl",
      ]),
      credentials_secret: value.credentialsSecret,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      mirror:
        value.mirror != null
          ? MirrorBodySerializer.serialize(value.mirror)
          : value.mirror,
      name: value.name,
      outbound_no_proxy: value.outboundNoProxy,
      outbound_proxy_url: value.outboundProxyUrl,
      remote_url: value.remoteUrl,
    };
  },
};
