// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PreviewsChoice, PreviewsChoiceSerializer } from "./previewsChoice.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** A piece of infrastructure a part needs, in the platform's own kinds. */
export interface Resource {
  config?: { [key: string]: unknown } | null | undefined;
  /**
   * The organization's existing resource (name or id) this one attaches instead of having one
   * made: never deleted by Yggdrasil, only detached (`postgres`, `bucket`).
   */
  existing?: string | null | undefined;
  id: string;
  kind: YggResourceKind;
  name: string;
  /** The slug of the part that owns it. */
  part: string;
  previews?: PreviewsChoice | null | undefined;
}

/** Converts `Resource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceSerializer = {
  parse(json: any, path = "$"): Resource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "existing",
        "id",
        "kind",
        "name",
        "part",
        "previews",
      ]),
      config:
        json["config"] != null
          ? decodeMap(json["config"], path, "config", (entry: any) => entry)
          : json["config"],
      existing:
        json["existing"] != null
          ? decodeString(json["existing"], path, "existing")
          : json["existing"],
      id: decodeString(json["id"], path, "id"),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      part: decodeString(json["part"], path, "part"),
      previews:
        json["previews"] != null
          ? PreviewsChoiceSerializer.parse(json["previews"], decodePath(path, "previews"))
          : json["previews"],
    };
  },

  serialize(value: Resource): any {
    return {
      ...extraProperties(value, [
        "config",
        "existing",
        "id",
        "kind",
        "name",
        "part",
        "previews",
      ]),
      config: value.config,
      existing: value.existing,
      id: value.id,
      kind: YggResourceKindSerializer.serialize(value.kind),
      name: value.name,
      part: value.part,
      previews:
        value.previews != null
          ? PreviewsChoiceSerializer.serialize(value.previews)
          : value.previews,
    };
  },
};
