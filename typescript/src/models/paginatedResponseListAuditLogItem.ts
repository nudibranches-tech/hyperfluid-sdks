// this file is @generated
import { extraProperties } from "../json.js";
import {
  type PaginatedResponseListAuditLogItemDataItem,
  PaginatedResponseListAuditLogItemDataItemSerializer,
} from "./paginatedResponseListAuditLogItemDataItem.js";
import { type PaginationMeta, PaginationMetaSerializer } from "./paginationMeta.js";

export interface PaginatedResponseListAuditLogItem {
  data: PaginatedResponseListAuditLogItemDataItem[];
  meta: PaginationMeta;
}

/** Converts `PaginatedResponseListAuditLogItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PaginatedResponseListAuditLogItemSerializer = {
  parse(json: any): PaginatedResponseListAuditLogItem {
    return {
      ...extraProperties(json, ["data", "meta"]),
      data: json["data"].map((item: any) =>
        PaginatedResponseListAuditLogItemDataItemSerializer.parse(item)
      ),
      meta: PaginationMetaSerializer.parse(json["meta"]),
    };
  },

  serialize(value: PaginatedResponseListAuditLogItem): any {
    return {
      ...extraProperties(value, ["data", "meta"]),
      data: value.data.map((item: any) =>
        PaginatedResponseListAuditLogItemDataItemSerializer.serialize(item)
      ),
      meta: PaginationMetaSerializer.serialize(value.meta),
    };
  },
};
