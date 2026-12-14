// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type DraftEventCapabilityVariant,
  DraftEventCapabilityVariantSerializer,
} from "./draftEventCapabilityVariant.js";
import {
  type DraftEventDoneVariant,
  DraftEventDoneVariantSerializer,
} from "./draftEventDoneVariant.js";
import {
  type DraftEventEntityVariant,
  DraftEventEntityVariantSerializer,
} from "./draftEventEntityVariant.js";
import {
  type DraftEventErrorVariant,
  DraftEventErrorVariantSerializer,
} from "./draftEventErrorVariant.js";
import {
  type DraftEventFieldVariant,
  DraftEventFieldVariantSerializer,
} from "./draftEventFieldVariant.js";
import {
  type DraftEventHookVariant,
  DraftEventHookVariantSerializer,
} from "./draftEventHookVariant.js";
import {
  type DraftEventItemVariant,
  DraftEventItemVariantSerializer,
} from "./draftEventItemVariant.js";
import {
  type DraftEventJourneyVariant,
  DraftEventJourneyVariantSerializer,
} from "./draftEventJourneyVariant.js";
import {
  type DraftEventQuestionVariant,
  DraftEventQuestionVariantSerializer,
} from "./draftEventQuestionVariant.js";
import {
  type DraftEventRoleVariant,
  DraftEventRoleVariantSerializer,
} from "./draftEventRoleVariant.js";
import {
  type DraftEventScreenVariant,
  DraftEventScreenVariantSerializer,
} from "./draftEventScreenVariant.js";
import {
  type DraftEventStateMachineVariant,
  DraftEventStateMachineVariantSerializer,
} from "./draftEventStateMachineVariant.js";
import {
  type DraftEventTaskVariant,
  DraftEventTaskVariantSerializer,
} from "./draftEventTaskVariant.js";
import {
  type DraftEventTermVariant,
  DraftEventTermVariantSerializer,
} from "./draftEventTermVariant.js";
import {
  type DraftEventVersionVariant,
  DraftEventVersionVariantSerializer,
} from "./draftEventVersionVariant.js";

export interface DraftEventCapability extends DraftEventCapabilityVariant {
  type: "capability";
}
export interface DraftEventItem extends DraftEventItemVariant {
  type: "item";
}
export interface DraftEventEntity extends DraftEventEntityVariant {
  type: "entity";
}
export interface DraftEventField extends DraftEventFieldVariant {
  type: "field";
}
export interface DraftEventStateMachine extends DraftEventStateMachineVariant {
  type: "state_machine";
}
export interface DraftEventHook extends DraftEventHookVariant {
  type: "hook";
}
export interface DraftEventRole extends DraftEventRoleVariant {
  type: "role";
}
export interface DraftEventTerm extends DraftEventTermVariant {
  type: "term";
}
export interface DraftEventScreen extends DraftEventScreenVariant {
  type: "screen";
}
export interface DraftEventJourney extends DraftEventJourneyVariant {
  type: "journey";
}
export interface DraftEventQuestion extends DraftEventQuestionVariant {
  type: "question";
}
export interface DraftEventVersion extends DraftEventVersionVariant {
  type: "version";
}
export interface DraftEventTask extends DraftEventTaskVariant {
  type: "task";
}
export interface DraftEventDone extends DraftEventDoneVariant {
  type: "done";
}
export interface DraftEventError extends DraftEventErrorVariant {
  type: "error";
}

/** One event of a streamed draft (`text/event-stream`, the event's JSON in `data:`). */
export type DraftEvent =
  | DraftEventCapability
  | DraftEventItem
  | DraftEventEntity
  | DraftEventField
  | DraftEventStateMachine
  | DraftEventHook
  | DraftEventRole
  | DraftEventTerm
  | DraftEventScreen
  | DraftEventJourney
  | DraftEventQuestion
  | DraftEventVersion
  | DraftEventTask
  | DraftEventDone
  | DraftEventError;

/** Converts `DraftEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventSerializer = {
  parse(json: any, path = "$"): DraftEvent {
    decodeObject(json, path);
    switch (json["type"]) {
      case "capability":
        return {
          ...DraftEventCapabilityVariantSerializer.parse(json, path),
          type: "capability",
        };
      case "item":
        return {
          ...DraftEventItemVariantSerializer.parse(json, path),
          type: "item",
        };
      case "entity":
        return {
          ...DraftEventEntityVariantSerializer.parse(json, path),
          type: "entity",
        };
      case "field":
        return {
          ...DraftEventFieldVariantSerializer.parse(json, path),
          type: "field",
        };
      case "state_machine":
        return {
          ...DraftEventStateMachineVariantSerializer.parse(json, path),
          type: "state_machine",
        };
      case "hook":
        return {
          ...DraftEventHookVariantSerializer.parse(json, path),
          type: "hook",
        };
      case "role":
        return {
          ...DraftEventRoleVariantSerializer.parse(json, path),
          type: "role",
        };
      case "term":
        return {
          ...DraftEventTermVariantSerializer.parse(json, path),
          type: "term",
        };
      case "screen":
        return {
          ...DraftEventScreenVariantSerializer.parse(json, path),
          type: "screen",
        };
      case "journey":
        return {
          ...DraftEventJourneyVariantSerializer.parse(json, path),
          type: "journey",
        };
      case "question":
        return {
          ...DraftEventQuestionVariantSerializer.parse(json, path),
          type: "question",
        };
      case "version":
        return {
          ...DraftEventVersionVariantSerializer.parse(json, path),
          type: "version",
        };
      case "task":
        return {
          ...DraftEventTaskVariantSerializer.parse(json, path),
          type: "task",
        };
      case "done":
        return {
          ...DraftEventDoneVariantSerializer.parse(json, path),
          type: "done",
        };
      case "error":
        return {
          ...DraftEventErrorVariantSerializer.parse(json, path),
          type: "error",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: DraftEvent): any {
    switch (value.type) {
      case "capability":
        return {
          ...DraftEventCapabilityVariantSerializer.serialize(value),
          type: "capability",
        };
      case "item":
        return {
          ...DraftEventItemVariantSerializer.serialize(value),
          type: "item",
        };
      case "entity":
        return {
          ...DraftEventEntityVariantSerializer.serialize(value),
          type: "entity",
        };
      case "field":
        return {
          ...DraftEventFieldVariantSerializer.serialize(value),
          type: "field",
        };
      case "state_machine":
        return {
          ...DraftEventStateMachineVariantSerializer.serialize(value),
          type: "state_machine",
        };
      case "hook":
        return {
          ...DraftEventHookVariantSerializer.serialize(value),
          type: "hook",
        };
      case "role":
        return {
          ...DraftEventRoleVariantSerializer.serialize(value),
          type: "role",
        };
      case "term":
        return {
          ...DraftEventTermVariantSerializer.serialize(value),
          type: "term",
        };
      case "screen":
        return {
          ...DraftEventScreenVariantSerializer.serialize(value),
          type: "screen",
        };
      case "journey":
        return {
          ...DraftEventJourneyVariantSerializer.serialize(value),
          type: "journey",
        };
      case "question":
        return {
          ...DraftEventQuestionVariantSerializer.serialize(value),
          type: "question",
        };
      case "version":
        return {
          ...DraftEventVersionVariantSerializer.serialize(value),
          type: "version",
        };
      case "task":
        return {
          ...DraftEventTaskVariantSerializer.serialize(value),
          type: "task",
        };
      case "done":
        return {
          ...DraftEventDoneVariantSerializer.serialize(value),
          type: "done",
        };
      case "error":
        return {
          ...DraftEventErrorVariantSerializer.serialize(value),
          type: "error",
        };
      default:
        return value;
    }
  },
};
