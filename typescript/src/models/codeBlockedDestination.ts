// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A destination the sandbox's egress policy refused. */
export interface CodeBlockedDestination {
  count: number;
  /**
   * A host name when DNS revealed it, else an address or a Cilium
   * identity.
   */
  destination: string;
  lastSeen: Date;
  port?: number | null | undefined;
}

/** Converts `CodeBlockedDestination` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeBlockedDestinationSerializer = {
  parse(json: any, path = "$"): CodeBlockedDestination {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "destination", "last_seen", "port"]),
      count: decodeInteger(json["count"], path, "count"),
      destination: decodeString(json["destination"], path, "destination"),
      lastSeen: decodeDateTime(json["last_seen"], path, "last_seen"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
    };
  },

  serialize(value: CodeBlockedDestination): any {
    return {
      ...extraProperties(value, ["count", "destination", "lastSeen", "port"]),
      count: value.count,
      destination: value.destination,
      last_seen: value.lastSeen,
      port: value.port,
    };
  },
};
