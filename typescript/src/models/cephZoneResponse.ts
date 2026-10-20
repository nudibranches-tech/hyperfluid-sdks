// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CephZoneResponse {
  /** Human-readable description */
  description?: string | null | undefined;
  /** Stable identifier for this zone */
  id: string;
  /** Display name of the zone */
  name: string;
}

/** Converts `CephZoneResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CephZoneResponseSerializer = {
  parse(json: any, path = "$"): CephZoneResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "id", "name"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CephZoneResponse): any {
    return {
      ...extraProperties(value, ["description", "id", "name"]),
      description: value.description,
      id: value.id,
      name: value.name,
    };
  },
};
