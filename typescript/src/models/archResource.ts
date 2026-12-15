// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FactOrigin, FactOriginSerializer } from "./factOrigin.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** Infrastructure the Spec declares that is not a database: a bucket, a secret. */
export interface ArchResource {
  declaredIn: FactOrigin;
  id: string;
  kind: YggResourceKind | (string & {});
  name: string;
  part: string;
}

/** Converts `ArchResource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchResourceSerializer = {
  parse(json: any, path = "$"): ArchResource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["declared_in", "id", "kind", "name", "part"]),
      declaredIn: FactOriginSerializer.parse(
        json["declared_in"],
        decodePath(path, "declared_in")
      ),
      id: decodeString(json["id"], path, "id"),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      part: decodeString(json["part"], path, "part"),
    };
  },

  serialize(value: ArchResource): any {
    return {
      ...extraProperties(value, ["declaredIn", "id", "kind", "name", "part"]),
      declared_in: FactOriginSerializer.serialize(value.declaredIn),
      id: value.id,
      kind: YggResourceKindSerializer.serialize(value.kind),
      name: value.name,
      part: value.part,
    };
  },
};
