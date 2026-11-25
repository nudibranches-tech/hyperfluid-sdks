// this file is @generated
import { decodeString } from "../decode.js";
/** Where a bot's notifier stands. */
export const MatrixBotPhase = {
  Pending: "pending",
  Connecting: "connecting",
  Connected: "connected",
  NeedsLogin: "needs_login",
  Degraded: "degraded",
  Disabled: "disabled",
  Unknown: "unknown",
} as const;
export type MatrixBotPhase = (typeof MatrixBotPhase)[keyof typeof MatrixBotPhase];

/** Converts `MatrixBotPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotPhaseSerializer = {
  parse(json: any, path = "$"): MatrixBotPhase {
    return decodeString(json, path) as MatrixBotPhase;
  },

  serialize(value: MatrixBotPhase | (string & {})): any {
    return value;
  },
};
