// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One install-time custom domain and the public app that serves it. */
export interface AppInstanceCustomDomain {
  /**
   * Template component name of a public ContainerApp (one declaring
   * `network.host`).
   */
  component: string;
  /** FQDN the org has verified, e.g. `git.acme.com`. */
  fqdn: string;
}

/** Converts `AppInstanceCustomDomain` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppInstanceCustomDomainSerializer = {
  parse(json: any, path = "$"): AppInstanceCustomDomain {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["component", "fqdn"]),
      component: decodeString(json["component"], path, "component"),
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
    };
  },

  serialize(value: AppInstanceCustomDomain): any {
    return {
      ...extraProperties(value, ["component", "fqdn"]),
      component: value.component,
      fqdn: value.fqdn,
    };
  },
};
