// this file is @generated
import { extraProperties } from "../json.js";
import { type QuestionInfo, QuestionInfoSerializer } from "./questionInfo.js";
/**
 * One opencode question request that is CURRENTLY pending (awaiting the
 * user's answers), normalized like `PendingPermission`. The list endpoint
 * returns ALL pending requests across ALL sessions of the workstation so the
 * browser can reconcile prompts it never saw on the socket.
 */
export interface PendingQuestion {
  /**
   * The asking tool call's id (`call_...`); matches the message part's
   * `call_id` so the UI can render the prompt inline in the thread.
   */
  callId?: string | null | undefined;
  /**
   * Opencode question request id (`que_...`); reply via the
   * `.../questions/{rid}/reply` route.
   */
  id: string;
  /**
   * Message the asking `question` tool call belongs to (`msg_...`), when
   * opencode linked the request to a tool call.
   */
  messageId?: string | null | undefined;
  /** The questions to put to the user, in order. */
  questions: QuestionInfo[];
  /** Opencode session id (`ses_...`) the request belongs to. */
  sessionId: string;
}

/** Converts `PendingQuestion` values from (`parse`) and to (`serialize`) their JSON form. */
export const PendingQuestionSerializer = {
  parse(json: any): PendingQuestion {
    return {
      ...extraProperties(json, [
        "call_id",
        "id",
        "message_id",
        "questions",
        "session_id",
      ]),
      callId: json["call_id"],
      id: json["id"],
      messageId: json["message_id"],
      questions: json["questions"].map((item: any) => QuestionInfoSerializer.parse(item)),
      sessionId: json["session_id"],
    };
  },

  serialize(value: PendingQuestion): any {
    return {
      ...extraProperties(value, ["callId", "id", "messageId", "questions", "sessionId"]),
      call_id: value.callId,
      id: value.id,
      message_id: value.messageId,
      questions: value.questions.map((item: any) =>
        QuestionInfoSerializer.serialize(item)
      ),
      session_id: value.sessionId,
    };
  },
};
