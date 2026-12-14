// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type AiDrafted, AiDraftedSerializer } from "./aiDrafted.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";
import { type Layer, LayerSerializer } from "./layer.js";
/**
 * One item that differs between two Specs read from git: its hash before and after, which is what
 * approvals bind to (ADR-0060 D7). Edges are items.
 */
export interface ItemDelta {
  aiDrafted?: (AiDrafted | (string & {})) | null | undefined;
  /** The item as the Change leaves it (absent for an item it removes). */
  bodyAfter?: unknown | undefined;
  /**
   * The item as it was before (absent for an item the Change adds): what the before/after of
   * the item drawer shows, field by field.
   */
  bodyBefore?: unknown | undefined;
  hashAfter?: string | null | undefined;
  hashBefore?: string | null | undefined;
  key: string;
  layer: Layer | (string & {});
  op: DeltaOp | (string & {});
  /**
   * Where it is written (`openspec/specs/<feature>/spec.md`, or the Change's delta file): the
   * feature it belongs to.
   */
  path?: string | undefined;
  /** The item in words: as the Change leaves it, or as it was for an item it removes. */
  title?: string | undefined;
  /** The words it had before, when the Change rewrote them. */
  titleBefore?: string | null | undefined;
}

/** Converts `ItemDelta` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemDeltaSerializer = {
  parse(json: any, path = "$"): ItemDelta {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ai_drafted",
        "body_after",
        "body_before",
        "hash_after",
        "hash_before",
        "key",
        "layer",
        "op",
        "path",
        "title",
        "title_before",
      ]),
      aiDrafted:
        json["ai_drafted"] != null
          ? AiDraftedSerializer.parse(json["ai_drafted"], decodePath(path, "ai_drafted"))
          : json["ai_drafted"],
      bodyAfter: json["body_after"],
      bodyBefore: json["body_before"],
      hashAfter:
        json["hash_after"] != null
          ? decodeString(json["hash_after"], path, "hash_after")
          : json["hash_after"],
      hashBefore:
        json["hash_before"] != null
          ? decodeString(json["hash_before"], path, "hash_before")
          : json["hash_before"],
      key: decodeString(json["key"], path, "key"),
      layer: LayerSerializer.parse(json["layer"], decodePath(path, "layer")),
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
      path: json["path"] != null ? decodeString(json["path"], path, "path") : undefined,
      title:
        json["title"] != null ? decodeString(json["title"], path, "title") : undefined,
      titleBefore:
        json["title_before"] != null
          ? decodeString(json["title_before"], path, "title_before")
          : json["title_before"],
    };
  },

  serialize(value: ItemDelta): any {
    return {
      ...extraProperties(value, [
        "aiDrafted",
        "bodyAfter",
        "bodyBefore",
        "hashAfter",
        "hashBefore",
        "key",
        "layer",
        "op",
        "path",
        "title",
        "titleBefore",
      ]),
      ai_drafted:
        value.aiDrafted != null
          ? AiDraftedSerializer.serialize(value.aiDrafted)
          : value.aiDrafted,
      body_after: value.bodyAfter,
      body_before: value.bodyBefore,
      hash_after: value.hashAfter,
      hash_before: value.hashBefore,
      key: value.key,
      layer: LayerSerializer.serialize(value.layer),
      op: DeltaOpSerializer.serialize(value.op),
      path: value.path,
      title: value.title,
      title_before: value.titleBefore,
    };
  },
};
