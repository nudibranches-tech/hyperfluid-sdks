// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The connection to save. `token` and `ca_pem` are write-only: the API never
 * returns them. A token is required when the address, root path or CA
 * changes: the stored one only goes to the Argo CD it was saved for.
 */
export interface PutArgocdConnectionRequest {
  /**
   * PEM certificates added to the roots the console trusts for this Argo CD
   * (at most 16 KiB). Omitted: the stored CA is kept while the address is
   * unchanged; an empty string removes it.
   */
  caPem?: string | null | undefined;
  /**
   * The cluster the applications deploy to, as Argo CD names it (a server
   * URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`.
   */
  destinationServer?: string | null | undefined;
  /** The AppProject the token is scoped to. */
  project: string;
  /** The project role token. Omitted: the stored token is kept. */
  token?: string | null | undefined;
  /** `https://host[:port][/rootpath]`, a DNS name. */
  url: string;
}

/** Converts `PutArgocdConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PutArgocdConnectionRequestSerializer = {
  parse(json: any, path = "$"): PutArgocdConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ca_pem",
        "destination_server",
        "project",
        "token",
        "url",
      ]),
      caPem:
        json["ca_pem"] != null
          ? decodeString(json["ca_pem"], path, "ca_pem")
          : json["ca_pem"],
      destinationServer:
        json["destination_server"] != null
          ? decodeString(json["destination_server"], path, "destination_server")
          : json["destination_server"],
      project: decodeString(json["project"], path, "project"),
      token:
        json["token"] != null
          ? decodeString(json["token"], path, "token")
          : json["token"],
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: PutArgocdConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "caPem",
        "destinationServer",
        "project",
        "token",
        "url",
      ]),
      ca_pem: value.caPem,
      destination_server: value.destinationServer,
      project: value.project,
      token: value.token,
      url: value.url,
    };
  },
};
