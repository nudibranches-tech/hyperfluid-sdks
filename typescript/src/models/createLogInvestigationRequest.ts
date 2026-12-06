// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvestigationSubject,
  InvestigationSubjectSerializer,
} from "./investigationSubject.js";
import { type LogView, LogViewSerializer } from "./logView.js";
import { type SelectedLogLine, SelectedLogLineSerializer } from "./selectedLogLine.js";

export interface CreateLogInvestigationRequest {
  /** 1 to 50 lines, at most 2000 characters each. */
  lines: SelectedLogLine[];
  /**
   * `sapience-logs` (the default) or `sapience-logs@next`; anything else is
   * refused with `MODEL_NOT_ALLOWED_FOR_LOGS`.
   */
  model?: string | null | undefined;
  /** At most 2000 characters. */
  question?: string | null | undefined;
  subject: InvestigationSubject;
  view: LogView;
}

/** Converts `CreateLogInvestigationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateLogInvestigationRequestSerializer = {
  parse(json: any, path = "$"): CreateLogInvestigationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["lines", "model", "question", "subject", "view"]),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        SelectedLogLineSerializer.parse(item, decodePath(p, i))
      ),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      question:
        json["question"] != null
          ? decodeString(json["question"], path, "question")
          : json["question"],
      subject: InvestigationSubjectSerializer.parse(
        json["subject"],
        decodePath(path, "subject")
      ),
      view: LogViewSerializer.parse(json["view"], decodePath(path, "view")),
    };
  },

  serialize(value: CreateLogInvestigationRequest): any {
    return {
      ...extraProperties(value, ["lines", "model", "question", "subject", "view"]),
      lines: value.lines.map((item: any) => SelectedLogLineSerializer.serialize(item)),
      model: value.model,
      question: value.question,
      subject: InvestigationSubjectSerializer.serialize(value.subject),
      view: LogViewSerializer.serialize(value.view),
    };
  },
};
