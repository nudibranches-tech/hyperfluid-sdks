// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type LogInvestigationEventMaskedTotalVariant,
  LogInvestigationEventMaskedTotalVariantSerializer,
} from "./logInvestigationEventMaskedTotalVariant.js";
import {
  type LogInvestigationEventReconnectVariant,
  LogInvestigationEventReconnectVariantSerializer,
} from "./logInvestigationEventReconnectVariant.js";
import {
  type LogInvestigationEventResultVariant,
  LogInvestigationEventResultVariantSerializer,
} from "./logInvestigationEventResultVariant.js";
import {
  type LogInvestigationEventRunStatusVariant,
  LogInvestigationEventRunStatusVariantSerializer,
} from "./logInvestigationEventRunStatusVariant.js";
import {
  type LogInvestigationEventStepFinishedVariant,
  LogInvestigationEventStepFinishedVariantSerializer,
} from "./logInvestigationEventStepFinishedVariant.js";
import {
  type LogInvestigationEventStepStartedVariant,
  LogInvestigationEventStepStartedVariantSerializer,
} from "./logInvestigationEventStepStartedVariant.js";
import {
  type LogInvestigationEventUserMessageVariant,
  LogInvestigationEventUserMessageVariantSerializer,
} from "./logInvestigationEventUserMessageVariant.js";

export interface LogInvestigationEventRunStatus
  extends LogInvestigationEventRunStatusVariant {
  kind: "run_status";
}
export interface LogInvestigationEventStepStarted
  extends LogInvestigationEventStepStartedVariant {
  kind: "step_started";
}
export interface LogInvestigationEventStepFinished
  extends LogInvestigationEventStepFinishedVariant {
  kind: "step_finished";
}
export interface LogInvestigationEventUserMessage
  extends LogInvestigationEventUserMessageVariant {
  kind: "user_message";
}
export interface LogInvestigationEventMaskedTotal
  extends LogInvestigationEventMaskedTotalVariant {
  kind: "masked_total";
}
export interface LogInvestigationEventResult extends LogInvestigationEventResultVariant {
  kind: "result";
}
export interface LogInvestigationEventReconnect
  extends LogInvestigationEventReconnectVariant {
  kind: "reconnect";
}

/**
 * One frame of a run's stream, and one row of its stored event log. `seq` is
 * gapless per run and is the order the events are stored in.
 */
export type LogInvestigationEvent =
  | LogInvestigationEventRunStatus
  | LogInvestigationEventStepStarted
  | LogInvestigationEventStepFinished
  | LogInvestigationEventUserMessage
  | LogInvestigationEventMaskedTotal
  | LogInvestigationEventResult
  | LogInvestigationEventReconnect;

/** Converts `LogInvestigationEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventSerializer = {
  parse(json: any, path = "$"): LogInvestigationEvent {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "run_status":
        return {
          ...LogInvestigationEventRunStatusVariantSerializer.parse(json, path),
          kind: "run_status",
        };
      case "step_started":
        return {
          ...LogInvestigationEventStepStartedVariantSerializer.parse(json, path),
          kind: "step_started",
        };
      case "step_finished":
        return {
          ...LogInvestigationEventStepFinishedVariantSerializer.parse(json, path),
          kind: "step_finished",
        };
      case "user_message":
        return {
          ...LogInvestigationEventUserMessageVariantSerializer.parse(json, path),
          kind: "user_message",
        };
      case "masked_total":
        return {
          ...LogInvestigationEventMaskedTotalVariantSerializer.parse(json, path),
          kind: "masked_total",
        };
      case "result":
        return {
          ...LogInvestigationEventResultVariantSerializer.parse(json, path),
          kind: "result",
        };
      case "reconnect":
        return {
          ...LogInvestigationEventReconnectVariantSerializer.parse(json, path),
          kind: "reconnect",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: LogInvestigationEvent): any {
    switch (value.kind) {
      case "run_status":
        return {
          ...LogInvestigationEventRunStatusVariantSerializer.serialize(value),
          kind: "run_status",
        };
      case "step_started":
        return {
          ...LogInvestigationEventStepStartedVariantSerializer.serialize(value),
          kind: "step_started",
        };
      case "step_finished":
        return {
          ...LogInvestigationEventStepFinishedVariantSerializer.serialize(value),
          kind: "step_finished",
        };
      case "user_message":
        return {
          ...LogInvestigationEventUserMessageVariantSerializer.serialize(value),
          kind: "user_message",
        };
      case "masked_total":
        return {
          ...LogInvestigationEventMaskedTotalVariantSerializer.serialize(value),
          kind: "masked_total",
        };
      case "result":
        return {
          ...LogInvestigationEventResultVariantSerializer.serialize(value),
          kind: "result",
        };
      case "reconnect":
        return {
          ...LogInvestigationEventReconnectVariantSerializer.serialize(value),
          kind: "reconnect",
        };
      default:
        return value;
    }
  },
};
