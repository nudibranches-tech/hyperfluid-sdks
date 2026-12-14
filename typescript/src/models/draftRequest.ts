// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DraftAnswer, DraftAnswerSerializer } from "./draftAnswer.js";
import { type DraftFocus, DraftFocusSerializer } from "./draftFocus.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
import { type FileSummary, FileSummarySerializer } from "./fileSummary.js";
/** What the browser sends to draft a Spec. */
export interface DraftRequest {
  /** What the person answered to the questions of the first draft, and anything they added. */
  answers?: DraftAnswer[] | undefined;
  current?: DraftSpec | null | undefined;
  file?: FileSummary | null | undefined;
  focus?: DraftFocus | null | undefined;
  /** The product's name, when they gave one. */
  name?: string | null | undefined;
  /** The group the product goes in. */
  parentId?: string | null | undefined;
  /** What the person wants, in their words (at most 4000 characters). */
  sentence: string;
}

/** Converts `DraftRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftRequestSerializer = {
  parse(json: any, path = "$"): DraftRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "answers",
        "current",
        "file",
        "focus",
        "name",
        "parent_id",
        "sentence",
      ]),
      answers:
        json["answers"] != null
          ? decodeList(
              json["answers"],
              path,
              "answers",
              (item: any, p: string, i: number) =>
                DraftAnswerSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      current:
        json["current"] != null
          ? DraftSpecSerializer.parse(json["current"], decodePath(path, "current"))
          : json["current"],
      file:
        json["file"] != null
          ? FileSummarySerializer.parse(json["file"], decodePath(path, "file"))
          : json["file"],
      focus:
        json["focus"] != null
          ? DraftFocusSerializer.parse(json["focus"], decodePath(path, "focus"))
          : json["focus"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      sentence: decodeString(json["sentence"], path, "sentence"),
    };
  },

  serialize(value: DraftRequest): any {
    return {
      ...extraProperties(value, [
        "answers",
        "current",
        "file",
        "focus",
        "name",
        "parentId",
        "sentence",
      ]),
      answers:
        value.answers != null
          ? value.answers.map((item: any) => DraftAnswerSerializer.serialize(item))
          : undefined,
      current:
        value.current != null
          ? DraftSpecSerializer.serialize(value.current)
          : value.current,
      file: value.file != null ? FileSummarySerializer.serialize(value.file) : value.file,
      focus:
        value.focus != null ? DraftFocusSerializer.serialize(value.focus) : value.focus,
      name: value.name,
      parent_id: value.parentId,
      sentence: value.sentence,
    };
  },
};
