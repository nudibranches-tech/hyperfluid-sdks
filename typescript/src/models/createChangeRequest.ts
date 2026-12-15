// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ChangeKind, ChangeKindSerializer } from "./changeKind.js";
import { type StartFrom, StartFromSerializer } from "./startFrom.js";

export interface CreateChangeRequest {
  kind?: ChangeKind | null | undefined;
  /** What the expert wants, in their words; required by `assist`. */
  sentence?: string | null | undefined;
  /** The folder of the Change under `openspec/changes/`; made from the title when absent. */
  slug?: string | null | undefined;
  startFrom: StartFrom;
  title: string;
  why: string;
}

/** Converts `CreateChangeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateChangeRequestSerializer = {
  parse(json: any, path = "$"): CreateChangeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "sentence",
        "slug",
        "start_from",
        "title",
        "why",
      ]),
      kind:
        json["kind"] != null
          ? ChangeKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      sentence:
        json["sentence"] != null
          ? decodeString(json["sentence"], path, "sentence")
          : json["sentence"],
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      startFrom: StartFromSerializer.parse(
        json["start_from"],
        decodePath(path, "start_from")
      ),
      title: decodeString(json["title"], path, "title"),
      why: decodeString(json["why"], path, "why"),
    };
  },

  serialize(value: CreateChangeRequest): any {
    return {
      ...extraProperties(value, [
        "kind",
        "sentence",
        "slug",
        "startFrom",
        "title",
        "why",
      ]),
      kind: value.kind != null ? ChangeKindSerializer.serialize(value.kind) : value.kind,
      sentence: value.sentence,
      slug: value.slug,
      start_from: StartFromSerializer.serialize(value.startFrom),
      title: value.title,
      why: value.why,
    };
  },
};
