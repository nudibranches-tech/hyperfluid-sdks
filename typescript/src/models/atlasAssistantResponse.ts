// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AtlasAssistantSource,
  AtlasAssistantSourceSerializer,
} from "./atlasAssistantSource.js";
import {
  type AtlasAssistantStatus,
  AtlasAssistantStatusSerializer,
} from "./atlasAssistantStatus.js";

export interface AtlasAssistantResponse {
  answer: string;
  model?: string | null | undefined;
  sources: AtlasAssistantSource[];
  status: AtlasAssistantStatus;
}

/** Converts `AtlasAssistantResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantResponseSerializer = {
  parse(json: any): AtlasAssistantResponse {
    return {
      ...extraProperties(json, ["answer", "model", "sources", "status"]),
      answer: json["answer"],
      model: json["model"],
      sources: json["sources"].map((item: any) =>
        AtlasAssistantSourceSerializer.parse(item)
      ),
      status: AtlasAssistantStatusSerializer.parse(json["status"]),
    };
  },

  serialize(value: AtlasAssistantResponse): any {
    return {
      ...extraProperties(value, ["answer", "model", "sources", "status"]),
      answer: value.answer,
      model: value.model,
      sources: value.sources.map((item: any) =>
        AtlasAssistantSourceSerializer.serialize(item)
      ),
      status: AtlasAssistantStatusSerializer.serialize(value.status),
    };
  },
};
