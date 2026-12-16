// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface StyleHistoryEntry {
  action: string;
  after?: unknown | undefined;
  before?: unknown | undefined;
  changeId?: string | null | undefined;
  changedAt: Date;
  /** Absent for what the platform did (`editors_cleared`). */
  changedBy?: string | null | undefined;
  changedByName?: string | null | undefined;
  id: string;
  productId?: string | null | undefined;
  version?: number | null | undefined;
}

/** Converts `StyleHistoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleHistoryEntrySerializer = {
  parse(json: any, path = "$"): StyleHistoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "after",
        "before",
        "change_id",
        "changed_at",
        "changed_by",
        "changed_by_name",
        "id",
        "product_id",
        "version",
      ]),
      action: decodeString(json["action"], path, "action"),
      after: json["after"],
      before: json["before"],
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
      changedAt: decodeDateTime(json["changed_at"], path, "changed_at"),
      changedBy:
        json["changed_by"] != null
          ? decodeString(json["changed_by"], path, "changed_by")
          : json["changed_by"],
      changedByName:
        json["changed_by_name"] != null
          ? decodeString(json["changed_by_name"], path, "changed_by_name")
          : json["changed_by_name"],
      id: decodeString(json["id"], path, "id"),
      productId:
        json["product_id"] != null
          ? decodeString(json["product_id"], path, "product_id")
          : json["product_id"],
      version:
        json["version"] != null
          ? decodeInteger(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: StyleHistoryEntry): any {
    return {
      ...extraProperties(value, [
        "action",
        "after",
        "before",
        "changeId",
        "changedAt",
        "changedBy",
        "changedByName",
        "id",
        "productId",
        "version",
      ]),
      action: value.action,
      after: value.after,
      before: value.before,
      change_id: value.changeId,
      changed_at: value.changedAt,
      changed_by: value.changedBy,
      changed_by_name: value.changedByName,
      id: value.id,
      product_id: value.productId,
      version: value.version,
    };
  },
};
