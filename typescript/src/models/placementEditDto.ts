// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** `placement` in a workload's patch body. */
export interface PlacementEditDto {
  /**
   * The placement group to move to at the next restart; `shared-pool` for
   * the shared pool. `null` (or blank) goes back to the defaults.
   */
  group?: string | null | undefined;
}

/** Converts `PlacementEditDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementEditDtoSerializer = {
  parse(json: any, path = "$"): PlacementEditDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group"]),
      group:
        json["group"] != null
          ? decodeString(json["group"], path, "group")
          : json["group"],
    };
  },

  serialize(value: PlacementEditDto): any {
    return {
      ...extraProperties(value, ["group"]),
      group: value.group,
    };
  },
};
