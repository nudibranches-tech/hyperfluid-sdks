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
import {
  type NormalizedMessage,
  NormalizedMessageSerializer,
} from "./normalizedMessage.js";
import { type TranscriptPart, TranscriptPartSerializer } from "./transcriptPart.js";
import { type TranscriptShape, TranscriptShapeSerializer } from "./transcriptShape.js";
/**
 * `GET …/runs/{id}/transcript`: the snapshot of the Builder's Code session, taken when the run
 * ended. It is rendered with the Code session pane's snapshot view.
 */
export interface RunTranscriptView {
  bytes: number;
  /** Kept at the run's end. Always true for a `code` snapshot, which is only taken then. */
  complete: boolean;
  /** When it was kept; absent while nothing was kept yet. */
  keptAt?: Date | null | undefined;
  /**
   * Code's normalized messages of the conversation and its sub-agents' (`session_id` tells
   * them apart), oldest first. Empty for a `parts` transcript.
   */
  messages: NormalizedMessage[];
  /** Why the transcript is empty ("the session could not be read") or cut. */
  note?: string | null | undefined;
  /** The Builder's own parts, for a transcript kept before it ran in Code. Empty otherwise. */
  parts: TranscriptPart[];
  runId: string;
  shape: TranscriptShape | (string & {});
}

/** Converts `RunTranscriptView` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunTranscriptViewSerializer = {
  parse(json: any, path = "$"): RunTranscriptView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes",
        "complete",
        "kept_at",
        "messages",
        "note",
        "parts",
        "run_id",
        "shape",
      ]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      complete: decodeBoolean(json["complete"], path, "complete"),
      keptAt:
        json["kept_at"] != null
          ? decodeDateTime(json["kept_at"], path, "kept_at")
          : json["kept_at"],
      messages: decodeList(
        json["messages"],
        path,
        "messages",
        (item: any, p: string, i: number) =>
          NormalizedMessageSerializer.parse(item, decodePath(p, i))
      ),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        TranscriptPartSerializer.parse(item, decodePath(p, i))
      ),
      runId: decodeString(json["run_id"], path, "run_id"),
      shape: TranscriptShapeSerializer.parse(json["shape"], decodePath(path, "shape")),
    };
  },

  serialize(value: RunTranscriptView): any {
    return {
      ...extraProperties(value, [
        "bytes",
        "complete",
        "keptAt",
        "messages",
        "note",
        "parts",
        "runId",
        "shape",
      ]),
      bytes: value.bytes,
      complete: value.complete,
      kept_at: value.keptAt,
      messages: value.messages.map((item: any) =>
        NormalizedMessageSerializer.serialize(item)
      ),
      note: value.note,
      parts: value.parts.map((item: any) => TranscriptPartSerializer.serialize(item)),
      run_id: value.runId,
      shape: TranscriptShapeSerializer.serialize(value.shape),
    };
  },
};
