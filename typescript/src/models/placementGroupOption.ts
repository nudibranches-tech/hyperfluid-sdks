// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One placement a tenant may choose. */
export interface PlacementGroupOption {
  /**
   * Written by the platform administrator, shown as is. Absent for the
   * shared pool.
   */
  description?: string | null | undefined;
  /**
   * Written by the platform administrator. Absent for the shared pool,
   * whose name the console takes from its translations.
   */
  displayName?: string | null | undefined;
  /**
   * The id a create or an edit sends as `placement_group`; `shared-pool`
   * for the shared pool.
   */
  id: string;
  /**
   * What a new workload of the asked product gets when the tenant chooses
   * nothing. Always `false` without a product.
   */
  isDefault: boolean;
  /**
   * Machines a workload placed there can land on. Machines shared with another group and closed
   * machines are left out.
   */
  machineCount: number;
  /** Whether this option is the built-in shared pool. */
  sharedPool: boolean;
  /** Distinct zones among those machines. */
  zoneCount: number;
}

/** Converts `PlacementGroupOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementGroupOptionSerializer = {
  parse(json: any, path = "$"): PlacementGroupOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "display_name",
        "id",
        "is_default",
        "machine_count",
        "shared_pool",
        "zone_count",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      id: decodeString(json["id"], path, "id"),
      isDefault: decodeBoolean(json["is_default"], path, "is_default"),
      machineCount: decodeInteger(json["machine_count"], path, "machine_count"),
      sharedPool: decodeBoolean(json["shared_pool"], path, "shared_pool"),
      zoneCount: decodeInteger(json["zone_count"], path, "zone_count"),
    };
  },

  serialize(value: PlacementGroupOption): any {
    return {
      ...extraProperties(value, [
        "description",
        "displayName",
        "id",
        "isDefault",
        "machineCount",
        "sharedPool",
        "zoneCount",
      ]),
      description: value.description,
      display_name: value.displayName,
      id: value.id,
      is_default: value.isDefault,
      machine_count: value.machineCount,
      shared_pool: value.sharedPool,
      zone_count: value.zoneCount,
    };
  },
};
