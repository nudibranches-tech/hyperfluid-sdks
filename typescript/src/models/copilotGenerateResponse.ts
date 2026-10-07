// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CopilotGenerateResponse {
    return {
      ...extraProperties(json, ["model", "notes", "widgets"]),
      model: json["model"],
      notes: json["notes"],
      widgets: json["widgets"].map((item: any) =>
        CopilotWidgetProposalSerializer.parse(item)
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
