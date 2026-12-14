// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditKind, EditKindSerializer } from "./editKind.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
/**
 * One edit of one item. `body` is the item as the caller wants it, by kind:
 * Need `{text, shall}`, Rule `{text}`, Example `{need, rules, given, when, then, title?}`,
 * Access `{role, entity, actions}`, Entity `{label, fields, id?}` (each field `{label, kind,
 * required?, values?, refers_to?, id?}`), Decision `{title, text?, status}`, Resource `{id, part,
 * kind, name, config?, existing?, previews?}` (as `resources.yaml` writes it; a modify keeps its
 * id and its kind).
 */
export interface ItemEdit {
  body?: unknown | undefined;
  /** The capability (`specs/<capability>/`) the item is written in. */
  capability: string;
  /** The item's hash as the caller read it: an item that changed since is 409 `item_moved`. */
  expectedHash?: string | null | undefined;
  /** The item to modify or remove; absent for an add, which gets the next display id. */
  itemId?: string | null | undefined;
  kind: EditKind;
  op: EditOp;
}

/** Converts `ItemEdit` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemEditSerializer = {
  parse(json: any, path = "$"): ItemEdit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "body",
        "capability",
        "expected_hash",
        "item_id",
        "kind",
        "op",
      ]),
      body: json["body"],
      capability: decodeString(json["capability"], path, "capability"),
      expectedHash:
        json["expected_hash"] != null
          ? decodeString(json["expected_hash"], path, "expected_hash")
          : json["expected_hash"],
      itemId:
        json["item_id"] != null
          ? decodeString(json["item_id"], path, "item_id")
          : json["item_id"],
      kind: EditKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
    };
  },

  serialize(value: ItemEdit): any {
    return {
      ...extraProperties(value, [
        "body",
        "capability",
        "expectedHash",
        "itemId",
        "kind",
        "op",
      ]),
      body: value.body,
      capability: value.capability,
      expected_hash: value.expectedHash,
      item_id: value.itemId,
      kind: EditKindSerializer.serialize(value.kind),
      op: EditOpSerializer.serialize(value.op),
    };
  },
};
