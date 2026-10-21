// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Where the platform serves an app of a given name in a given harbor. */
export interface ContainerAppPlatformUrlResponse {
  /**
   * The hostname under the platform apps base domain. `None` when the
   * platform has not published its apps base domain to the console: the app
   * still gets a platform route, but its name is only known once the
   * operator reports it in `status.endpoint`.
   */
  fqdn?: string | null | undefined;
  /** The `spec.network.host` label the app would be created with. */
  host: string;
  /**
   * `https://<fqdn>` — the URL the app answers on with no custom domain.
   * `None` iff `fqdn` is.
   */
  url?: string | null | undefined;
}

/** Converts `ContainerAppPlatformUrlResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppPlatformUrlResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppPlatformUrlResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fqdn", "host", "url"]),
      fqdn:
        json["fqdn"] != null ? decodeString(json["fqdn"], path, "fqdn") : json["fqdn"],
      host: decodeString(json["host"], path, "host"),
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
    };
  },

  serialize(value: ContainerAppPlatformUrlResponse): any {
    return {
      ...extraProperties(value, ["fqdn", "host", "url"]),
      fqdn: value.fqdn,
      host: value.host,
      url: value.url,
    };
  },
};
