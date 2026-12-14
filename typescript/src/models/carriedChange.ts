// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ChangeKind, ChangeKindSerializer } from "./changeKind.js";
/** A Change a release carries, as its page lists it. */
export interface CarriedChange {
  authorId: string;
  id: string;
  kind: ChangeKind | (string & {});
  number: number;
  title: string;
}

/** Converts `CarriedChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const CarriedChangeSerializer = {
  parse(json: any, path = "$"): CarriedChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["author_id", "id", "kind", "number", "title"]),
      authorId: decodeString(json["author_id"], path, "author_id"),
      id: decodeString(json["id"], path, "id"),
      kind: ChangeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      number: decodeInteger(json["number"], path, "number"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: CarriedChange): any {
    return {
      ...extraProperties(value, ["authorId", "id", "kind", "number", "title"]),
      author_id: value.authorId,
      id: value.id,
      kind: ChangeKindSerializer.serialize(value.kind),
      number: value.number,
      title: value.title,
    };
  },
};
