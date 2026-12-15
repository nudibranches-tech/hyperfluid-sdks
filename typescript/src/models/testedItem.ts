// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Example, ExampleSerializer } from "./example.js";
import { type ItemKind, ItemKindSerializer } from "./itemKind.js";
/** A Spec item a test of the Build proves, as the Spec at the built commit states it. */
export interface TestedItem {
  /** The feature it is written in, as the Spec page names it (`?capability=`). */
  capability?: string | null | undefined;
  example?: Example | null | undefined;
  id: string;
  /** `<node>/<kind>/<id>`, as `BuildTest.item_keys` names it. */
  key: string;
  kind: ItemKind | (string & {});
  /** The Rule's text, when the item is a Rule. */
  rule?: string | null | undefined;
  title: string;
}

/** Converts `TestedItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestedItemSerializer = {
  parse(json: any, path = "$"): TestedItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capability",
        "example",
        "id",
        "key",
        "kind",
        "rule",
        "title",
      ]),
      capability:
        json["capability"] != null
          ? decodeString(json["capability"], path, "capability")
          : json["capability"],
      example:
        json["example"] != null
          ? ExampleSerializer.parse(json["example"], decodePath(path, "example"))
          : json["example"],
      id: decodeString(json["id"], path, "id"),
      key: decodeString(json["key"], path, "key"),
      kind: ItemKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      rule:
        json["rule"] != null ? decodeString(json["rule"], path, "rule") : json["rule"],
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: TestedItem): any {
    return {
      ...extraProperties(value, [
        "capability",
        "example",
        "id",
        "key",
        "kind",
        "rule",
        "title",
      ]),
      capability: value.capability,
      example:
        value.example != null
          ? ExampleSerializer.serialize(value.example)
          : value.example,
      id: value.id,
      key: value.key,
      kind: ItemKindSerializer.serialize(value.kind),
      rule: value.rule,
      title: value.title,
    };
  },
};
