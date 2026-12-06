// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InvestigationSubjectView,
  InvestigationSubjectViewSerializer,
} from "./investigationSubjectView.js";
import {
  type LogInvestigationEvent,
  LogInvestigationEventSerializer,
} from "./logInvestigationEvent.js";
import {
  type LogInvestigationResult,
  LogInvestigationResultSerializer,
} from "./logInvestigationResult.js";
import { type LogView, LogViewSerializer } from "./logView.js";
import { type MaskedCount, MaskedCountSerializer } from "./maskedCount.js";
import { type PauseReason, PauseReasonSerializer } from "./pauseReason.js";
import { type RunOutcome, RunOutcomeSerializer } from "./runOutcome.js";
import { type RunStatus, RunStatusSerializer } from "./runStatus.js";
import { type SelectedLogLine, SelectedLogLineSerializer } from "./selectedLogLine.js";

export interface LogInvestigationResponse {
  createdAt: Date;
  elapsedMs: number;
  events: LogInvestigationEvent[];
  feedbackUseful?: boolean | null | undefined;
  finishedAt?: Date | null | undefined;
  id: string;
  /** The lines the run started from, as masked before they reached the model. */
  lines: SelectedLogLine[];
  masked: MaskedCount;
  model: string;
  outcome?: (RunOutcome | (string & {})) | null | undefined;
  pauseReason?: (PauseReason | (string & {})) | null | undefined;
  question?: string | null | undefined;
  result?: LogInvestigationResult | null | undefined;
  status: RunStatus | (string & {});
  step: number;
  stepsMax: number;
  subject: InvestigationSubjectView;
  tokensMax: number;
  tokensUsed: number;
  turn: number;
  view: LogView;
}

/** Converts `LogInvestigationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationResponseSerializer = {
  parse(json: any, path = "$"): LogInvestigationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "elapsed_ms",
        "events",
        "feedback_useful",
        "finished_at",
        "id",
        "lines",
        "masked",
        "model",
        "outcome",
        "pause_reason",
        "question",
        "result",
        "status",
        "step",
        "steps_max",
        "subject",
        "tokens_max",
        "tokens_used",
        "turn",
        "view",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      elapsedMs: decodeInteger(json["elapsed_ms"], path, "elapsed_ms"),
      events: decodeList(
        json["events"],
        path,
        "events",
        (item: any, p: string, i: number) =>
          LogInvestigationEventSerializer.parse(item, decodePath(p, i))
      ),
      feedbackUseful:
        json["feedback_useful"] != null
          ? decodeBoolean(json["feedback_useful"], path, "feedback_useful")
          : json["feedback_useful"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        SelectedLogLineSerializer.parse(item, decodePath(p, i))
      ),
      masked: MaskedCountSerializer.parse(json["masked"], decodePath(path, "masked")),
      model: decodeString(json["model"], path, "model"),
      outcome:
        json["outcome"] != null
          ? RunOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome"))
          : json["outcome"],
      pauseReason:
        json["pause_reason"] != null
          ? PauseReasonSerializer.parse(
              json["pause_reason"],
              decodePath(path, "pause_reason")
            )
          : json["pause_reason"],
      question:
        json["question"] != null
          ? decodeString(json["question"], path, "question")
          : json["question"],
      result:
        json["result"] != null
          ? LogInvestigationResultSerializer.parse(
              json["result"],
              decodePath(path, "result")
            )
          : json["result"],
      status: RunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      step: decodeInteger(json["step"], path, "step"),
      stepsMax: decodeInteger(json["steps_max"], path, "steps_max"),
      subject: InvestigationSubjectViewSerializer.parse(
        json["subject"],
        decodePath(path, "subject")
      ),
      tokensMax: decodeInteger(json["tokens_max"], path, "tokens_max"),
      tokensUsed: decodeInteger(json["tokens_used"], path, "tokens_used"),
      turn: decodeInteger(json["turn"], path, "turn"),
      view: LogViewSerializer.parse(json["view"], decodePath(path, "view")),
    };
  },

  serialize(value: LogInvestigationResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "elapsedMs",
        "events",
        "feedbackUseful",
        "finishedAt",
        "id",
        "lines",
        "masked",
        "model",
        "outcome",
        "pauseReason",
        "question",
        "result",
        "status",
        "step",
        "stepsMax",
        "subject",
        "tokensMax",
        "tokensUsed",
        "turn",
        "view",
      ]),
      created_at: value.createdAt,
      elapsed_ms: value.elapsedMs,
      events: value.events.map((item: any) =>
        LogInvestigationEventSerializer.serialize(item)
      ),
      feedback_useful: value.feedbackUseful,
      finished_at: value.finishedAt,
      id: value.id,
      lines: value.lines.map((item: any) => SelectedLogLineSerializer.serialize(item)),
      masked: MaskedCountSerializer.serialize(value.masked),
      model: value.model,
      outcome:
        value.outcome != null
          ? RunOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
      pause_reason:
        value.pauseReason != null
          ? PauseReasonSerializer.serialize(value.pauseReason)
          : value.pauseReason,
      question: value.question,
      result:
        value.result != null
          ? LogInvestigationResultSerializer.serialize(value.result)
          : value.result,
      status: RunStatusSerializer.serialize(value.status),
      step: value.step,
      steps_max: value.stepsMax,
      subject: InvestigationSubjectViewSerializer.serialize(value.subject),
      tokens_max: value.tokensMax,
      tokens_used: value.tokensUsed,
      turn: value.turn,
      view: LogViewSerializer.serialize(value.view),
    };
  },
};
