// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * One custom egress host's path, as the operator rendered it: open or
 * closed, and why (`EgressOpen`, `DisabledBySecurityRule`,
 * `SecurityRuleUnknown`, `ClusterAddress`, `NodeAddress`,
 * `ClusterAddressesUnknown`, `TaskNamespacePending`, `HostRefused`,
 * `PortsRefused`, `DuplicateHost`).
 */
export interface ExternalEgressPathResponse {
  host: string;
  open: boolean;
  ports: number[];
  reason: string;
}

/** Converts `ExternalEgressPathResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalEgressPathResponseSerializer = {
  parse(json: any, path = "$"): ExternalEgressPathResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["host", "open", "ports", "reason"]),
      host: decodeString(json["host"], path, "host"),
      open: decodeBoolean(json["open"], path, "open"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        decodeInteger(item, p, i)
      ),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: ExternalEgressPathResponse): any {
    return {
      ...extraProperties(value, ["host", "open", "ports", "reason"]),
      host: value.host,
      open: value.open,
      ports: value.ports,
      reason: value.reason,
    };
  },
};
