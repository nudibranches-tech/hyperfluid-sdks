// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface DroppedDestinationDto {
  count: number;
  destination: string;
  /** `fqdn` | `cidr`. */
  kind: string;
  lastSeen: string;
  port?: number | null | undefined;
  protocol?: string | null | undefined;
  resourceKind?: string | null | undefined;
  resourceName?: string | null | undefined;
}

/** Converts `DroppedDestinationDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const DroppedDestinationDtoSerializer = {
  parse(json: any, path = "$"): DroppedDestinationDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "count",
        "destination",
        "kind",
        "last_seen",
        "port",
        "protocol",
        "resource_kind",
        "resource_name",
      ]),
      count: decodeInteger(json["count"], path, "count"),
      destination: decodeString(json["destination"], path, "destination"),
      kind: decodeString(json["kind"], path, "kind"),
      lastSeen: decodeString(json["last_seen"], path, "last_seen"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      protocol:
        json["protocol"] != null
          ? decodeString(json["protocol"], path, "protocol")
          : json["protocol"],
      resourceKind:
        json["resource_kind"] != null
          ? decodeString(json["resource_kind"], path, "resource_kind")
          : json["resource_kind"],
      resourceName:
        json["resource_name"] != null
          ? decodeString(json["resource_name"], path, "resource_name")
          : json["resource_name"],
    };
  },

  serialize(value: DroppedDestinationDto): any {
    return {
      ...extraProperties(value, [
        "count",
        "destination",
        "kind",
        "lastSeen",
        "port",
        "protocol",
        "resourceKind",
        "resourceName",
      ]),
      count: value.count,
      destination: value.destination,
      kind: value.kind,
      last_seen: value.lastSeen,
      port: value.port,
      protocol: value.protocol,
      resource_kind: value.resourceKind,
      resource_name: value.resourceName,
    };
  },
};
