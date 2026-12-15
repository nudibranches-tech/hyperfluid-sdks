// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ProgressEventCreatedVariant,
  ProgressEventCreatedVariantSerializer,
} from "./progressEventCreatedVariant.js";
import {
  type ProgressEventDoneVariant,
  ProgressEventDoneVariantSerializer,
} from "./progressEventDoneVariant.js";
import {
  type ProgressEventFailedVariant,
  ProgressEventFailedVariantSerializer,
} from "./progressEventFailedVariant.js";
import {
  type ProgressEventStartedVariant,
  ProgressEventStartedVariantSerializer,
} from "./progressEventStartedVariant.js";
import {
  type ProgressEventStepVariant,
  ProgressEventStepVariantSerializer,
} from "./progressEventStepVariant.js";
import {
  type ProgressEventStepsVariant,
  ProgressEventStepsVariantSerializer,
} from "./progressEventStepsVariant.js";

export interface ProgressEventSteps extends ProgressEventStepsVariant {
  type: "steps";
}
export interface ProgressEventStep extends ProgressEventStepVariant {
  type: "step";
}
export interface ProgressEventCreated extends ProgressEventCreatedVariant {
  type: "created";
}
export interface ProgressEventStarted extends ProgressEventStartedVariant {
  type: "started";
}
export interface ProgressEventDone extends ProgressEventDoneVariant {
  type: "done";
}
export interface ProgressEventFailed extends ProgressEventFailedVariant {
  type: "failed";
}

/** One event of a long action (`text/event-stream`, the event's JSON in `data:`). */
export type ProgressEvent =
  | ProgressEventSteps
  | ProgressEventStep
  | ProgressEventCreated
  | ProgressEventStarted
  | ProgressEventDone
  | ProgressEventFailed;

/** Converts `ProgressEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventSerializer = {
  parse(json: any, path = "$"): ProgressEvent {
    decodeObject(json, path);
    switch (json["type"]) {
      case "steps":
        return {
          ...ProgressEventStepsVariantSerializer.parse(json, path),
          type: "steps",
        };
      case "step":
        return {
          ...ProgressEventStepVariantSerializer.parse(json, path),
          type: "step",
        };
      case "created":
        return {
          ...ProgressEventCreatedVariantSerializer.parse(json, path),
          type: "created",
        };
      case "started":
        return {
          ...ProgressEventStartedVariantSerializer.parse(json, path),
          type: "started",
        };
      case "done":
        return {
          ...ProgressEventDoneVariantSerializer.parse(json, path),
          type: "done",
        };
      case "failed":
        return {
          ...ProgressEventFailedVariantSerializer.parse(json, path),
          type: "failed",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ProgressEvent): any {
    switch (value.type) {
      case "steps":
        return {
          ...ProgressEventStepsVariantSerializer.serialize(value),
          type: "steps",
        };
      case "step":
        return {
          ...ProgressEventStepVariantSerializer.serialize(value),
          type: "step",
        };
      case "created":
        return {
          ...ProgressEventCreatedVariantSerializer.serialize(value),
          type: "created",
        };
      case "started":
        return {
          ...ProgressEventStartedVariantSerializer.serialize(value),
          type: "started",
        };
      case "done":
        return {
          ...ProgressEventDoneVariantSerializer.serialize(value),
          type: "done",
        };
      case "failed":
        return {
          ...ProgressEventFailedVariantSerializer.serialize(value),
          type: "failed",
        };
      default:
        return value;
    }
  },
};
