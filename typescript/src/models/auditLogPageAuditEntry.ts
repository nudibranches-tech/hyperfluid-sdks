// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AuditLogPageAuditEntryDataItem,
  AuditLogPageAuditEntryDataItemSerializer,
} from "./auditLogPageAuditEntryDataItem.js";
/**
 * One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a
 * reader pages forward by `next_cursor` until `has_more` is false.
 */
export interface AuditLogPageAuditEntry {
  data: AuditLogPageAuditEntryDataItem[];
  hasMore: boolean;
  /** Pass back as `cursor` for the next page; `None` on the last page. */
  nextCursor?: string | null | undefined;
  /**
   * Earliest instant the read covered: the caller's `from`, or the default window's start.
   * Rows older than this were not searched.
   */
  windowStart: Date;
}

/** Converts `AuditLogPageAuditEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogPageAuditEntrySerializer = {
  parse(json: any, path = "$"): AuditLogPageAuditEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "has_more", "next_cursor", "window_start"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        AuditLogPageAuditEntryDataItemSerializer.parse(item, decodePath(p, i))
      ),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
      windowStart: decodeDateTime(json["window_start"], path, "window_start"),
    };
  },

  serialize(value: AuditLogPageAuditEntry): any {
    return {
      ...extraProperties(value, ["data", "hasMore", "nextCursor", "windowStart"]),
      data: value.data.map((item: any) =>
        AuditLogPageAuditEntryDataItemSerializer.serialize(item)
      ),
      has_more: value.hasMore,
      next_cursor: value.nextCursor,
      window_start: value.windowStart,
    };
  },
};
