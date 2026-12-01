// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type LinkPort, LinkPortSerializer } from "./linkPort.js";
/** The service link behind an edge. */
export interface EdgeLink {
  /**
   * When the console first registered the link. A dropped edge last seen
   * before it predates the link.
   */
  createdAt: Date;
  /**
   * `None` when an end of the link is hidden from the caller: the name would
   * spell it.
   */
  name?: string | null | undefined;
  /**
   * The `(port, protocol)` pairs the link opens; empty until the operator
   * resolved them.
   */
  ports: LinkPort[];
  /** The operator reports the link ready. */
  ready: boolean;
}

/** Converts `EdgeLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeLinkSerializer = {
  parse(json: any, path = "$"): EdgeLink {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["created_at", "name", "ports", "ready"]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        LinkPortSerializer.parse(item, decodePath(p, i))
      ),
      ready: decodeBoolean(json["ready"], path, "ready"),
    };
  },

  serialize(value: EdgeLink): any {
    return {
      ...extraProperties(value, ["createdAt", "name", "ports", "ready"]),
      created_at: value.createdAt,
      name: value.name,
      ports: value.ports.map((item: any) => LinkPortSerializer.serialize(item)),
      ready: value.ready,
    };
  },
};
