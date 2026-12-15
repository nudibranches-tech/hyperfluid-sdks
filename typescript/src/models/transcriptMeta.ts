// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TranscriptShape, TranscriptShapeSerializer } from "./transcriptShape.js";
/** What `RunView.transcript` says of the kept transcript, without its messages. */
export interface TranscriptMeta {
  bytes: number;
  complete: boolean;
  keptAt: Date;
  /** Why there is none, or part of it is left out. */
  note?: string | null | undefined;
  /** How many messages (or, for `parts`, parts) it holds. */
  parts: number;
  shape: TranscriptShape | (string & {});
}

/** Converts `TranscriptMeta` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptMetaSerializer = {
  parse(json: any, path = "$"): TranscriptMeta {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes",
        "complete",
        "kept_at",
        "note",
        "parts",
        "shape",
      ]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      complete: decodeBoolean(json["complete"], path, "complete"),
      keptAt: decodeDateTime(json["kept_at"], path, "kept_at"),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      parts: decodeInteger(json["parts"], path, "parts"),
      shape: TranscriptShapeSerializer.parse(json["shape"], decodePath(path, "shape")),
    };
  },

  serialize(value: TranscriptMeta): any {
    return {
      ...extraProperties(value, [
        "bytes",
        "complete",
        "keptAt",
        "note",
        "parts",
        "shape",
      ]),
      bytes: value.bytes,
      complete: value.complete,
      kept_at: value.keptAt,
      note: value.note,
      parts: value.parts,
      shape: TranscriptShapeSerializer.serialize(value.shape),
    };
  },
};
