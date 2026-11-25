// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MirrorStateResponse,
  MirrorStateResponseSerializer,
} from "./mirrorStateResponse.js";

export interface RegistryProxyResponse {
  credentialsSecret?: string | null | undefined;
  /** Why the proxy is not ready, or the last reconcile message. */
  message?: string | null | undefined;
  mirror?: MirrorStateResponse | null | undefined;
  /** The upstream slug, the key of every proxy route. */
  name: string;
  outboundProxyUrl?: string | null | undefined;
  /**
   * The reference prefix clients pull through, once reconciled:
   * `<org>.rg.<base>/<harbor>/proxy-<name>/`.
   */
  pullPrefix?: string | null | undefined;
  ready: boolean;
  /** Host the upstream's images are named with (`docker.io`), once reconciled. */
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
