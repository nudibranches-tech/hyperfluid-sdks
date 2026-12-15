// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type FieldKind, FieldKindSerializer } from "./fieldKind.js";
/** A field of an entity. */
export interface DraftEventFieldVariant {
  capability: string;
  entity: string;
  id: string;
  kind: FieldKind | (string & {});
  label: string;
  op: EditOp | (string & {});
  refersTo?: string | null | undefined;
  required: boolean;
  type: "field";
  values: string[];
}

/** Converts `DraftEventFieldVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventFieldVariantSerializer = {
  parse(json: any, path = "$"): DraftEventFieldVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capability",
        "entity",
        "id",
        "kind",
        "label",
        "op",
        "refers_to",
        "required",
        "type",
        "values",
      ]),
      capability: decodeString(json["capability"], path, "capability"),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      kind: FieldKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label: decodeString(json["label"], path, "label"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      refersTo:
        json["refers_to"] != null
          ? decodeString(json["refers_to"], path, "refers_to")
          : json["refers_to"],
      required: decodeBoolean(json["required"], path, "required"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "field")
          : "field",
      values: decodeList(
        json["values"],
        path,
        "values",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: DraftEventFieldVariant): any {
    return {
      ...extraProperties(value, [
        "capability",
        "entity",
        "id",
        "kind",
        "label",
        "op",
        "refersTo",
        "required",
        "type",
        "values",
      ]),
      capability: value.capability,
      entity: value.entity,
      id: value.id,
      kind: FieldKindSerializer.serialize(value.kind),
      label: value.label,
      op: EditOpSerializer.serialize(value.op),
      refers_to: value.refersTo,
      required: value.required,
      type: value.type ?? "field",
      values: value.values,
    };
  },
};
