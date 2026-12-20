// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type LlmAsyncJobView, LlmAsyncJobViewSerializer } from "./llmAsyncJobView.js";
/** One page of jobs, newest first. The next page passes the last `id` as `after`. */
export interface LlmAsyncJobList {
  data: LlmAsyncJobView[];
  hasMore: boolean;
}

/** Converts `LlmAsyncJobList` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncJobListSerializer = {
  parse(json: any, path = "$"): LlmAsyncJobList {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "has_more"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        LlmAsyncJobViewSerializer.parse(item, decodePath(p, i))
      ),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
    };
  },

  serialize(value: LlmAsyncJobList): any {
    return {
      ...extraProperties(value, ["data", "hasMore"]),
      data: value.data.map((item: any) => LlmAsyncJobViewSerializer.serialize(item)),
      has_more: value.hasMore,
    };
  },
};
