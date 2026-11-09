// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type OptionProbability,
  OptionProbabilitySerializer,
} from "./optionProbability.js";
import { type QuestionKind, QuestionKindSerializer } from "./questionKind.js";

export interface DecisionAnswer {
  id?: string | null | undefined;
  index: number;
  /** Top option for `choice`/`noul`; absent for `score`. */
  label?: string | null | undefined;
  /** Sums to 1 (±1e-9). `choice`: request order. `noul`/`score`: [yes, no]. */
  options: OptionProbability[];
  /** `score` only: P(yes) in [0,1]. */
  score?: number | null | undefined;
  type: QuestionKind | (string & {});
}

/** Converts `DecisionAnswer` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionAnswerSerializer = {
  parse(json: any, path = "$"): DecisionAnswer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "index", "label", "options", "score", "type"]),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      index: decodeInteger(json["index"], path, "index"),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      options: decodeList(
        json["options"],
        path,
        "options",
        (item: any, p: string, i: number) =>
          OptionProbabilitySerializer.parse(item, decodePath(p, i))
      ),
      score:
        json["score"] != null
          ? decodeNumber(json["score"], path, "score")
          : json["score"],
      type: QuestionKindSerializer.parse(json["type"], decodePath(path, "type")),
    };
  },

  serialize(value: DecisionAnswer): any {
    return {
      ...extraProperties(value, ["id", "index", "label", "options", "score", "type"]),
      id: value.id,
      index: value.index,
      label: value.label,
      options: value.options.map((item: any) =>
        OptionProbabilitySerializer.serialize(item)
      ),
      score: value.score,
      type: QuestionKindSerializer.serialize(value.type),
    };
  },
};
