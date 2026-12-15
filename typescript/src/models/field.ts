// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type FieldKind, FieldKindSerializer } from "./fieldKind.js";

export interface Field {
  id: string;
  kind: FieldKind;
  label: string;
  /** The entity a `ref` points to. */
  refersTo?: string | null | undefined;
  required: boolean;
  /** The allowed values of an `enum`; empty for every other kind. */
  values?: string[] | undefined;
}

/** Converts `Field` values from (`parse`) and to (`serialize`) their JSON form. */
export const FieldSerializer = {
  parse(json: any, path = "$"): Field {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "id",
        "kind",
        "label",
        "refers_to",
        "required",
        "values",
      ]),
      id: decodeString(json["id"], path, "id"),
      kind: FieldKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label: decodeString(json["label"], path, "label"),
      refersTo:
        json["refers_to"] != null
          ? decodeString(json["refers_to"], path, "refers_to")
          : json["refers_to"],
      required: decodeBoolean(json["required"], path, "required"),
      values:
        json["values"] != null
          ? decodeList(
              json["values"],
              path,
              "values",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: Field): any {
    return {
      ...extraProperties(value, [
        "id",
        "kind",
        "label",
        "refersTo",
        "required",
        "values",
      ]),
      id: value.id,
      kind: FieldKindSerializer.serialize(value.kind),
      label: value.label,
      refers_to: value.refersTo,
      required: value.required,
      values: value.values,
    };
  },
};
