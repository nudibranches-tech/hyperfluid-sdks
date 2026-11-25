// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DeclaredKind, DeclaredKindSerializer } from "./declaredKind.js";
/** The declared object that allows an edge: what removing makes it stop. */
export interface DeclaredBy {
  kind: DeclaredKind | (string & {});
  /** The service link's name, or the exposed resource's name. */
  name: string;
  /** For a public endpoint, the resource that exposes it. */
  resourceKind?: string | null | undefined;
}

/** Converts `DeclaredBy` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredBySerializer = {
  parse(json: any, path = "$"): DeclaredBy {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "resource_kind"]),
      kind: DeclaredKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      resourceKind:
        json["resource_kind"] != null
          ? decodeString(json["resource_kind"], path, "resource_kind")
          : json["resource_kind"],
    };
  },

  serialize(value: DeclaredBy): any {
    return {
      ...extraProperties(value, ["kind", "name", "resourceKind"]),
      kind: DeclaredKindSerializer.serialize(value.kind),
      name: value.name,
      resource_kind: value.resourceKind,
    };
  },
};
