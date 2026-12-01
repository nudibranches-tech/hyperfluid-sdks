// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlacementSource, PlacementSourceSerializer } from "./placementSource.js";
/** One end of a placement: a group, named for the tenant. */
export interface WorkloadPlacementGroupRef {
  /**
   * The group's name, as the platform administrator wrote it. `None` for
   * the shared pool (the console names it from its translations) and for a
   * group that no longer exists.
   */
  displayName?: string | null | undefined;
  /** The group id; `shared-pool` for the shared pool. */
  group: string;
  /** Whether this is the built-in shared pool (D7). */
  sharedPool: boolean;
  source: PlacementSource | (string & {});
}

/** Converts `WorkloadPlacementGroupRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadPlacementGroupRefSerializer = {
  parse(json: any, path = "$"): WorkloadPlacementGroupRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display_name", "group", "shared_pool", "source"]),
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      group: decodeString(json["group"], path, "group"),
      sharedPool: decodeBoolean(json["shared_pool"], path, "shared_pool"),
      source: PlacementSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: WorkloadPlacementGroupRef): any {
    return {
      ...extraProperties(value, ["displayName", "group", "sharedPool", "source"]),
      display_name: value.displayName,
      group: value.group,
      shared_pool: value.sharedPool,
      source: PlacementSourceSerializer.serialize(value.source),
    };
  },
};
