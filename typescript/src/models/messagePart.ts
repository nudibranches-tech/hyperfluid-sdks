// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type MessagePartCommandReportVariant,
  MessagePartCommandReportVariantSerializer,
} from "./messagePartCommandReportVariant.js";
import {
  type MessagePartFileVariant,
  MessagePartFileVariantSerializer,
} from "./messagePartFileVariant.js";
import {
  type MessagePartPatchVariant,
  MessagePartPatchVariantSerializer,
} from "./messagePartPatchVariant.js";
import {
  type MessagePartReasoningVariant,
  MessagePartReasoningVariantSerializer,
} from "./messagePartReasoningVariant.js";
import {
  type MessagePartSubagentReportVariant,
  MessagePartSubagentReportVariantSerializer,
} from "./messagePartSubagentReportVariant.js";
import {
  type MessagePartTextVariant,
  MessagePartTextVariantSerializer,
} from "./messagePartTextVariant.js";
import {
  type MessagePartToolVariant,
  MessagePartToolVariantSerializer,
} from "./messagePartToolVariant.js";

export interface MessagePartText extends MessagePartTextVariant {
  kind: "text";
}
export interface MessagePartReasoning extends MessagePartReasoningVariant {
  kind: "reasoning";
}
export interface MessagePartTool extends MessagePartToolVariant {
  kind: "tool";
}
export interface MessagePartSubagentReport extends MessagePartSubagentReportVariant {
  kind: "subagent_report";
}
export interface MessagePartCommandReport extends MessagePartCommandReportVariant {
  kind: "command_report";
}
export interface MessagePartPatch extends MessagePartPatchVariant {
  kind: "patch";
}
export interface MessagePartFile extends MessagePartFileVariant {
  kind: "file";
}

/**
 * One renderable piece of an agent turn. opencode emits a rich part stream
 * (prose, reasoning, tool calls, filesystem patches); we surface the agentic
 * ones so the UI can show what the agent DID — files read/edited, commands
 * run, diffs applied — not just its final prose. `kind` is the discriminator.
 */
export type MessagePart =
  | MessagePartText
  | MessagePartReasoning
  | MessagePartTool
  | MessagePartSubagentReport
  | MessagePartCommandReport
  | MessagePartPatch
  | MessagePartFile;

/** Converts `MessagePart` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartSerializer = {
  parse(json: any, path = "$"): MessagePart {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "text":
        return {
          ...MessagePartTextVariantSerializer.parse(json, path),
          kind: "text",
        };
      case "reasoning":
        return {
          ...MessagePartReasoningVariantSerializer.parse(json, path),
          kind: "reasoning",
        };
      case "tool":
        return {
          ...MessagePartToolVariantSerializer.parse(json, path),
          kind: "tool",
        };
      case "subagent_report":
        return {
          ...MessagePartSubagentReportVariantSerializer.parse(json, path),
          kind: "subagent_report",
        };
      case "command_report":
        return {
          ...MessagePartCommandReportVariantSerializer.parse(json, path),
          kind: "command_report",
        };
      case "patch":
        return {
          ...MessagePartPatchVariantSerializer.parse(json, path),
          kind: "patch",
        };
      case "file":
        return {
          ...MessagePartFileVariantSerializer.parse(json, path),
          kind: "file",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: MessagePart): any {
    switch (value.kind) {
      case "text":
        return {
          ...MessagePartTextVariantSerializer.serialize(value),
          kind: "text",
        };
      case "reasoning":
        return {
          ...MessagePartReasoningVariantSerializer.serialize(value),
          kind: "reasoning",
        };
      case "tool":
        return {
          ...MessagePartToolVariantSerializer.serialize(value),
          kind: "tool",
        };
      case "subagent_report":
        return {
          ...MessagePartSubagentReportVariantSerializer.serialize(value),
          kind: "subagent_report",
        };
      case "command_report":
        return {
          ...MessagePartCommandReportVariantSerializer.serialize(value),
          kind: "command_report",
        };
      case "patch":
        return {
          ...MessagePartPatchVariantSerializer.serialize(value),
          kind: "patch",
        };
      case "file":
        return {
          ...MessagePartFileVariantSerializer.serialize(value),
          kind: "file",
        };
      default:
        return value;
    }
  },
};
