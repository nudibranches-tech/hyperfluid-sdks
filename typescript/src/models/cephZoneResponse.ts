// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): CephZoneResponse {
    return {
      ...extraProperties(json, ["description", "id", "name"]),
      description: json["description"],
      id: json["id"],
      name: json["name"],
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
