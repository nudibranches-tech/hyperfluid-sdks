// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): DeclaredNetwork {
    decodeObject(json, path);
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
      egressPolicy: decodeBoolean(json["egress_policy"], path, "egress_policy"),
      exposed: decodeBoolean(json["exposed"], path, "exposed"),
      exposureHosts: decodeList(
        json["exposure_hosts"],
        path,
        "exposure_hosts",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      ingressPolicy: decodeBoolean(json["ingress_policy"], path, "ingress_policy"),
      linksIn: decodeList(
        json["links_in"],
        path,
        "links_in",
        (item: any, p: string, i: number) =>
          DeclaredLinkSerializer.parse(item, decodePath(p, i))
      ),
      linksOut: decodeList(
        json["links_out"],
        path,
        "links_out",
        (item: any, p: string, i: number) =>
          DeclaredLinkSerializer.parse(item, decodePath(p, i))
      ),
      networkIsolation:
        json["network_isolation"] != null
          ? decodeString(json["network_isolation"], path, "network_isolation")
          : json["network_isolation"],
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
