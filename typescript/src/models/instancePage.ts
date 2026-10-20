// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): InstancePage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "has_more",
        "instances",
        "limit",
        "object_type_id",
        "offset",
      ]),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
      instances: decodeList(
        json["instances"],
        path,
        "instances",
        (item: any, p: string, i: number) =>
          ObjectInstanceSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      objectTypeId: decodeString(json["object_type_id"], path, "object_type_id"),
      offset: decodeInteger(json["offset"], path, "offset"),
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
