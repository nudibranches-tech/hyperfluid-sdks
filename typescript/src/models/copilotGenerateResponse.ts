// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CopilotWidgetProposal,
  CopilotWidgetProposalSerializer,
} from "./copilotWidgetProposal.js";

export interface CopilotGenerateResponse {
  /** Model that produced the proposals. */
  model: string;
  /** Copilot commentary shown in the chat (assumptions, caveats). */
  notes?: string | null | undefined;
  widgets: CopilotWidgetProposal[];
}

/** Converts `CopilotGenerateResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopilotGenerateResponseSerializer = {
  parse(json: any, path = "$"): CopilotGenerateResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "notes", "widgets"]),
      model: decodeString(json["model"], path, "model"),
      notes:
        json["notes"] != null
          ? decodeString(json["notes"], path, "notes")
          : json["notes"],
      widgets: decodeList(
        json["widgets"],
        path,
        "widgets",
        (item: any, p: string, i: number) =>
          CopilotWidgetProposalSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CopilotGenerateResponse): any {
    return {
      ...extraProperties(value, ["model", "notes", "widgets"]),
      model: value.model,
      notes: value.notes,
      widgets: value.widgets.map((item: any) =>
        CopilotWidgetProposalSerializer.serialize(item)
      ),
    };
  },
};
