// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeInteger, decodeObject } from "../decode.js";
/** What `RunView.transcript` says of the kept transcript, without its parts. */
export interface TranscriptMeta {
  bytes: number;
  complete: boolean;
  keptAt: Date;
  parts: number;
}

/** Converts `TranscriptMeta` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptMetaSerializer = {
  parse(json: any, path = "$"): TranscriptMeta {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bytes", "complete", "kept_at", "parts"]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      complete: decodeBoolean(json["complete"], path, "complete"),
      keptAt: decodeDateTime(json["kept_at"], path, "kept_at"),
      parts: decodeInteger(json["parts"], path, "parts"),
    };
  },

  serialize(value: TranscriptMeta): any {
    return {
      ...extraProperties(value, ["bytes", "complete", "keptAt", "parts"]),
      bytes: value.bytes,
      complete: value.complete,
      kept_at: value.keptAt,
      parts: value.parts,
    };
  },
};
