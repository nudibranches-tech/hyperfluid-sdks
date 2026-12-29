// this file is @generated
import { decodeString } from "../decode.js";

export const McpCallReason = {
  WriteToolsOff: "write_tools_off",
  NeedsReview: "needs_review",
  ToolNotApproved: "tool_not_approved",
  ToolNotEnabled: "tool_not_enabled",
  CallerNotAllowed: "caller_not_allowed",
  CertificationMissing: "certification_missing",
  LimitReached: "limit_reached",
  ArgumentsTooLarge: "arguments_too_large",
  RequestNotAccepted: "request_not_accepted",
  DataTagsNotAccepted: "data_tags_not_accepted",
  ServerSuspended: "server_suspended",
  ServerNotReady: "server_not_ready",
  GatewayUnavailable: "gateway_unavailable",
  GatewayStopped: "gateway_stopped",
  ToolError: "tool_error",
  ServerError: "server_error",
  ServerUnreachable: "server_unreachable",
  ConnectionLost: "connection_lost",
  InvalidAnswer: "invalid_answer",
  ResultTooLarge: "result_too_large",
  NoAnswerInTime: "no_answer_in_time",
  CallerLeft: "caller_left",
  NoOutcomeRecorded: "no_outcome_recorded",
  Other: "other",
} as const;
export type McpCallReason = (typeof McpCallReason)[keyof typeof McpCallReason];

/** Converts `McpCallReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallReasonSerializer = {
  parse(json: any, path = "$"): McpCallReason {
    return decodeString(json, path) as McpCallReason;
  },

  serialize(value: McpCallReason | (string & {})): any {
    return value;
  },
};
