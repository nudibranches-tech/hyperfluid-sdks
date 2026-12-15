// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TemplateResourceKind,
  TemplateResourceKindSerializer,
} from "./templateResourceKind.js";
/** A platform resource a template provisions. */
export interface TemplateResource {
  kind: TemplateResourceKind | (string & {});
  /**
   * The resource's id in the Spec (`db`, `files`); each environment's resource is named after
   * it and the product (`ygg-<slug>-db`).
   */
  name: string;
}

/** Converts `TemplateResource` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateResourceSerializer = {
  parse(json: any, path = "$"): TemplateResource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: TemplateResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: TemplateResource): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: TemplateResourceKindSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
