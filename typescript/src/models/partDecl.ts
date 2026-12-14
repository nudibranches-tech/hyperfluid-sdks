// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PartKind, PartKindSerializer } from "./partKind.js";
/** A Part as the repository declares it. */
export interface PartDecl {
  kind: PartKind | (string & {});
  name: string;
  /** Its directory, relative to the product's path. */
  path: string;
  slug: string;
}

/** Converts `PartDecl` values from (`parse`) and to (`serialize`) their JSON form. */
export const PartDeclSerializer = {
  parse(json: any, path = "$"): PartDecl {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "path", "slug"]),
      kind: PartKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: PartDecl): any {
    return {
      ...extraProperties(value, ["kind", "name", "path", "slug"]),
      kind: PartKindSerializer.serialize(value.kind),
      name: value.name,
      path: value.path,
      slug: value.slug,
    };
  },
};
