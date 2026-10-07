// this file is @generated
import { extraProperties } from "../json.js";
import { type ObjectInstance, ObjectInstanceSerializer } from "./objectInstance.js";
/** A page of instances plus the cursor echoed back and whether more rows exist. */
export interface InstancePage {
  /**
   * `true` when the backing table has at least one more row past this page
   * (computed by over-fetching one row, so it needs no `COUNT(*)`).
   */
  hasMore: boolean;
  instances: ObjectInstance[];
  limit: number;
  objectTypeId: string;
  offset: number;
}

/** Converts `InstancePage` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstancePageSerializer = {
  parse(json: any): InstancePage {
    return {
      ...extraProperties(json, [
        "has_more",
        "instances",
        "limit",
        "object_type_id",
        "offset",
      ]),
      hasMore: json["has_more"],
      instances: json["instances"].map((item: any) =>
        ObjectInstanceSerializer.parse(item)
      ),
      limit: json["limit"],
      objectTypeId: json["object_type_id"],
      offset: json["offset"],
    };
  },

  serialize(value: InstancePage): any {
    return {
      ...extraProperties(value, [
        "hasMore",
        "instances",
        "limit",
        "objectTypeId",
        "offset",
      ]),
      has_more: value.hasMore,
      instances: value.instances.map((item: any) =>
        ObjectInstanceSerializer.serialize(item)
      ),
      limit: value.limit,
      object_type_id: value.objectTypeId,
      offset: value.offset,
    };
  },
};
