// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvestigationResourceKind,
  InvestigationResourceKindSerializer,
} from "./investigationResourceKind.js";

export interface ResourceRef {
  harborSlug: string;
  id: string;
  kind: InvestigationResourceKind | (string & {});
  name: string;
}

/** Converts `ResourceRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceRefSerializer = {
  parse(json: any, path = "$"): ResourceRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_slug", "id", "kind", "name"]),
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      id: decodeString(json["id"], path, "id"),
      kind: InvestigationResourceKindSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: ResourceRef): any {
    return {
      ...extraProperties(value, ["harborSlug", "id", "kind", "name"]),
      harbor_slug: value.harborSlug,
      id: value.id,
      kind: InvestigationResourceKindSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
