// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TemplatePart, TemplatePartSerializer } from "./templatePart.js";
import { type TemplateResource, TemplateResourceSerializer } from "./templateResource.js";
/** The starting architecture of a new product (glossary: Template). */
export interface Template {
  /** `internal-web-app-python-v3`. */
  id: string;
  /** "Internal web app (Python) 3". */
  name: string;
  parts: TemplatePart[];
  /**
   * The platform resources the template starts a product with, one per environment (template
   * 3: a PostgreSQL database and a bucket); empty for a template keeping SQLite on a volume.
   */
  resources?: TemplateResource[] | undefined;
  /** The template signs people in: Access items can be enforced. */
  signIn: boolean;
}

/** Converts `Template` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateSerializer = {
  parse(json: any, path = "$"): Template {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "parts", "resources", "sign_in"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        TemplatePartSerializer.parse(item, decodePath(p, i))
      ),
      resources:
        json["resources"] != null
          ? decodeList(
              json["resources"],
              path,
              "resources",
              (item: any, p: string, i: number) =>
                TemplateResourceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      signIn: decodeBoolean(json["sign_in"], path, "sign_in"),
    };
  },

  serialize(value: Template): any {
    return {
      ...extraProperties(value, ["id", "name", "parts", "resources", "signIn"]),
      id: value.id,
      name: value.name,
      parts: value.parts.map((item: any) => TemplatePartSerializer.serialize(item)),
      resources:
        value.resources != null
          ? value.resources.map((item: any) => TemplateResourceSerializer.serialize(item))
          : undefined,
      sign_in: value.signIn,
    };
  },
};
