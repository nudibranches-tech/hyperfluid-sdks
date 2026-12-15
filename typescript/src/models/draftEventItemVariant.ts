// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
/** An item of a capability, checked. */
export interface DraftEventItemVariant {
  /**
   * The item: Need `{text, shall}`, Rule `{text}`, Access `{role, entity, actions}`, Example
   * `{need, rules, title, given, when, then}`.
   */
  body: { [key: string]: unknown };
  capability: string;
  id: string;
  /** `need`, `rule`, `access` or `example`. */
  kind: string;
  op: EditOp | (string & {});
  type: "item";
}

/** Converts `DraftEventItemVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventItemVariantSerializer = {
  parse(json: any, path = "$"): DraftEventItemVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "capability", "id", "kind", "op", "type"]),
      body: decodeMap(json["body"], path, "body", (entry: any) => entry),
      capability: decodeString(json["capability"], path, "capability"),
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "item")
          : "item",
    };
  },

  serialize(value: DraftEventItemVariant): any {
    return {
      ...extraProperties(value, ["body", "capability", "id", "kind", "op", "type"]),
      body: value.body,
      capability: value.capability,
      id: value.id,
      kind: value.kind,
      op: EditOpSerializer.serialize(value.op),
      type: value.type ?? "item",
    };
  },
};
