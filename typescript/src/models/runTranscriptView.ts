// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TranscriptPart, TranscriptPartSerializer } from "./transcriptPart.js";
/** `GET …/runs/{id}/transcript`. */
export interface RunTranscriptView {
  bytes: number;
  /** Kept at the run's end. A transcript kept while the run worked may lack its last minute. */
  complete: boolean;
  /** When it was kept; absent while nothing was kept yet. */
  keptAt?: Date | null | undefined;
  parts: TranscriptPart[];
  runId: string;
}

/** Converts `RunTranscriptView` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunTranscriptViewSerializer = {
  parse(json: any, path = "$"): RunTranscriptView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bytes", "complete", "kept_at", "parts", "run_id"]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      complete: decodeBoolean(json["complete"], path, "complete"),
      keptAt:
        json["kept_at"] != null
          ? decodeDateTime(json["kept_at"], path, "kept_at")
          : json["kept_at"],
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        TranscriptPartSerializer.parse(item, decodePath(p, i))
      ),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: RunTranscriptView): any {
    return {
      ...extraProperties(value, ["bytes", "complete", "keptAt", "parts", "runId"]),
      bytes: value.bytes,
      complete: value.complete,
      kept_at: value.keptAt,
      parts: value.parts.map((item: any) => TranscriptPartSerializer.serialize(item)),
      run_id: value.runId,
    };
  },
};
