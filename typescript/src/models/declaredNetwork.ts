// this file is @generated
import { extraProperties } from "../json.js";
import { type DeclaredLink, DeclaredLinkSerializer } from "./declaredLink.js";

export interface DeclaredNetwork {
  egressPolicy: boolean;
  exposed: boolean;
  exposureHosts: string[];
  ingressPolicy: boolean;
  linksIn: DeclaredLink[];
  linksOut: DeclaredLink[];
  networkIsolation?: string | null | undefined;
}

/** Converts `DeclaredNetwork` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredNetworkSerializer = {
  parse(json: any): DeclaredNetwork {
    return {
      ...extraProperties(json, [
        "egress_policy",
        "exposed",
        "exposure_hosts",
        "ingress_policy",
        "links_in",
        "links_out",
        "network_isolation",
      ]),
      egressPolicy: json["egress_policy"],
      exposed: json["exposed"],
      exposureHosts: json["exposure_hosts"],
      ingressPolicy: json["ingress_policy"],
      linksIn: json["links_in"].map((item: any) => DeclaredLinkSerializer.parse(item)),
      linksOut: json["links_out"].map((item: any) => DeclaredLinkSerializer.parse(item)),
      networkIsolation: json["network_isolation"],
    };
  },

  serialize(value: DeclaredNetwork): any {
    return {
      ...extraProperties(value, [
        "egressPolicy",
        "exposed",
        "exposureHosts",
        "ingressPolicy",
        "linksIn",
        "linksOut",
        "networkIsolation",
      ]),
      egress_policy: value.egressPolicy,
      exposed: value.exposed,
      exposure_hosts: value.exposureHosts,
      ingress_policy: value.ingressPolicy,
      links_in: value.linksIn.map((item: any) => DeclaredLinkSerializer.serialize(item)),
      links_out: value.linksOut.map((item: any) =>
        DeclaredLinkSerializer.serialize(item)
      ),
      network_isolation: value.networkIsolation,
    };
  },
};
