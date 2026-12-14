// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** A resource of the app, by kind and id. */
export interface ResourceFact {
  id: string;
  kind: YggResourceKind | (string & {});
}

/** Converts `ResourceFact` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceFactSerializer = {
  parse(json: any, path = "$"): ResourceFact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind"]),
      id: decodeString(json["id"], path, "id"),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: ResourceFact): any {
    return {
      ...extraProperties(value, ["id", "kind"]),
      id: value.id,
      kind: YggResourceKindSerializer.serialize(value.kind),
    };
  },
};
