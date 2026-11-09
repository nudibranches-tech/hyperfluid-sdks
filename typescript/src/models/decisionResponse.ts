// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DecisionAnswer, DecisionAnswerSerializer } from "./decisionAnswer.js";
import { type DecisionUsage, DecisionUsageSerializer } from "./decisionUsage.js";

export interface DecisionResponse {
  /** One per question, in request order. */
  answers: DecisionAnswer[];
  /** `dec-<uuid v4>` (the gateway request id). */
  id: string;
  /** The name the caller addressed (flavor or model). */
  model: string;
  /** Always `decision`. */
  object: string;
  usage: DecisionUsage;
}

/** Converts `DecisionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionResponseSerializer = {
  parse(json: any, path = "$"): DecisionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answers", "id", "model", "object", "usage"]),
      answers: decodeList(
        json["answers"],
        path,
        "answers",
        (item: any, p: string, i: number) =>
          DecisionAnswerSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      model: decodeString(json["model"], path, "model"),
      object: decodeString(json["object"], path, "object"),
      usage: DecisionUsageSerializer.parse(json["usage"], decodePath(path, "usage")),
    };
  },

  serialize(value: DecisionResponse): any {
    return {
      ...extraProperties(value, ["answers", "id", "model", "object", "usage"]),
      answers: value.answers.map((item: any) => DecisionAnswerSerializer.serialize(item)),
      id: value.id,
      model: value.model,
      object: value.object,
      usage: DecisionUsageSerializer.serialize(value.usage),
    };
  },
};
