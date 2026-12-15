// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ComponentOrigin, ComponentOriginSerializer } from "./componentOrigin.js";
/** A component observed in the renders (`data-ygg-component`): a fact, never written by a person. */
export interface DesignComponent {
  /** As the marker says it (`data-table@1.0`, `product/activity-gauge`). */
  marker: string;
  name: string;
  origin: ComponentOrigin | (string & {});
  version?: string | null | undefined;
}

/** Converts `DesignComponent` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignComponentSerializer = {
  parse(json: any, path = "$"): DesignComponent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["marker", "name", "origin", "version"]),
      marker: decodeString(json["marker"], path, "marker"),
      name: decodeString(json["name"], path, "name"),
      origin: ComponentOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: DesignComponent): any {
    return {
      ...extraProperties(value, ["marker", "name", "origin", "version"]),
      marker: value.marker,
      name: value.name,
      origin: ComponentOriginSerializer.serialize(value.origin),
      version: value.version,
    };
  },
};
