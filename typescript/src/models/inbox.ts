// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type InboxItem, InboxItemSerializer } from "./inboxItem.js";
import { type InboxUnread, InboxUnreadSerializer } from "./inboxUnread.js";
/** What `GET inbox` returns. */
export interface Inbox {
  /** What waits on the caller, the oldest first. */
  items: InboxItem[];
  /**
   * The first step of each product that waits on a person, the caller or not: the catalog's
   * "Next" column. A product with none is absent.
   */
  next: InboxItem[];
  /** Changes, or whole products, whose state could not be read. */
  unread: InboxUnread[];
}

/** Converts `Inbox` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxSerializer = {
  parse(json: any, path = "$"): Inbox {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "next", "unread"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        InboxItemSerializer.parse(item, decodePath(p, i))
      ),
      next: decodeList(json["next"], path, "next", (item: any, p: string, i: number) =>
        InboxItemSerializer.parse(item, decodePath(p, i))
      ),
      unread: decodeList(
        json["unread"],
        path,
        "unread",
        (item: any, p: string, i: number) =>
          InboxUnreadSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: Inbox): any {
    return {
      ...extraProperties(value, ["items", "next", "unread"]),
      items: value.items.map((item: any) => InboxItemSerializer.serialize(item)),
      next: value.next.map((item: any) => InboxItemSerializer.serialize(item)),
      unread: value.unread.map((item: any) => InboxUnreadSerializer.serialize(item)),
    };
  },
};
