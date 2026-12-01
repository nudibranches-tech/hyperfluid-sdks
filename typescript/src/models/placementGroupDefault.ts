// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlacementSource, PlacementSourceSerializer } from "./placementSource.js";
/** The default a new workload of a product gets, and the level it comes from. */
export interface PlacementGroupDefault {
  /** The group id (`shared-pool` included). */
  group: string;
  source: PlacementSource | (string & {});
}

/** Converts `PlacementGroupDefault` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementGroupDefaultSerializer = {
  parse(json: any, path = "$"): PlacementGroupDefault {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group", "source"]),
      group: decodeString(json["group"], path, "group"),
      source: PlacementSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: PlacementGroupDefault): any {
    return {
      ...extraProperties(value, ["group", "source"]),
      group: value.group,
      source: PlacementSourceSerializer.serialize(value.source),
    };
  },
};
