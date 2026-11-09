// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  status: AtlasAssistantStatus | (string & {});
}

/** Converts `AtlasAssistantResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantResponseSerializer = {
  parse(json: any, path = "$"): AtlasAssistantResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answer", "model", "sources", "status"]),
      answer: decodeString(json["answer"], path, "answer"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) =>
          AtlasAssistantSourceSerializer.parse(item, decodePath(p, i))
      ),
      status: AtlasAssistantStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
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
