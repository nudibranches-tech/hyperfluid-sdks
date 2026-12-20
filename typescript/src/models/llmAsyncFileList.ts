// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type LlmAsyncFileView, LlmAsyncFileViewSerializer } from "./llmAsyncFileView.js";
/** One page of files, newest first. */
export interface LlmAsyncFileList {
  data: LlmAsyncFileView[];
  hasMore: boolean;
}

/** Converts `LlmAsyncFileList` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncFileListSerializer = {
  parse(json: any, path = "$"): LlmAsyncFileList {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "has_more"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        LlmAsyncFileViewSerializer.parse(item, decodePath(p, i))
      ),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
    };
  },

  serialize(value: LlmAsyncFileList): any {
    return {
      ...extraProperties(value, ["data", "hasMore"]),
      data: value.data.map((item: any) => LlmAsyncFileViewSerializer.serialize(item)),
      has_more: value.hasMore,
    };
  },
};
