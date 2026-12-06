// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InvestigationSubjectView,
  InvestigationSubjectViewSerializer,
} from "./investigationSubjectView.js";
import { type RunOutcome, RunOutcomeSerializer } from "./runOutcome.js";
import { type RunStatus, RunStatusSerializer } from "./runStatus.js";

export interface LogInvestigationSummary {
  createdAt: Date;
  feedbackUseful?: boolean | null | undefined;
  finishedAt?: Date | null | undefined;
  id: string;
  outcome?: (RunOutcome | (string & {})) | null | undefined;
  question?: string | null | undefined;
  status: RunStatus | (string & {});
  stepsTotal: number;
  subject: InvestigationSubjectView;
}

/** Converts `LogInvestigationSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationSummarySerializer = {
  parse(json: any, path = "$"): LogInvestigationSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "feedback_useful",
        "finished_at",
        "id",
        "outcome",
        "question",
        "status",
        "steps_total",
        "subject",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      feedbackUseful:
        json["feedback_useful"] != null
          ? decodeBoolean(json["feedback_useful"], path, "feedback_useful")
          : json["feedback_useful"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      outcome:
        json["outcome"] != null
          ? RunOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome"))
          : json["outcome"],
      question:
        json["question"] != null
          ? decodeString(json["question"], path, "question")
          : json["question"],
      status: RunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      stepsTotal: decodeInteger(json["steps_total"], path, "steps_total"),
      subject: InvestigationSubjectViewSerializer.parse(
        json["subject"],
        decodePath(path, "subject")
      ),
    };
  },

  serialize(value: LogInvestigationSummary): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "feedbackUseful",
        "finishedAt",
        "id",
        "outcome",
        "question",
        "status",
        "stepsTotal",
        "subject",
      ]),
      created_at: value.createdAt,
      feedback_useful: value.feedbackUseful,
      finished_at: value.finishedAt,
      id: value.id,
      outcome:
        value.outcome != null
          ? RunOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
      question: value.question,
      status: RunStatusSerializer.serialize(value.status),
      steps_total: value.stepsTotal,
      subject: InvestigationSubjectViewSerializer.serialize(value.subject),
    };
  },
};
