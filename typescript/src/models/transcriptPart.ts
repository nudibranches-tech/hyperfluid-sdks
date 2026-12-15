// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type TranscriptPartCommandVariant,
  TranscriptPartCommandVariantSerializer,
} from "./transcriptPartCommandVariant.js";
import {
  type TranscriptPartEditVariant,
  TranscriptPartEditVariantSerializer,
} from "./transcriptPartEditVariant.js";
import {
  type TranscriptPartMessageVariant,
  TranscriptPartMessageVariantSerializer,
} from "./transcriptPartMessageVariant.js";
import {
  type TranscriptPartOmittedVariant,
  TranscriptPartOmittedVariantSerializer,
} from "./transcriptPartOmittedVariant.js";

export interface TranscriptPartMessage extends TranscriptPartMessageVariant {
  kind: "message";
}
export interface TranscriptPartCommand extends TranscriptPartCommandVariant {
  kind: "command";
}
export interface TranscriptPartEdit extends TranscriptPartEditVariant {
  kind: "edit";
}
export interface TranscriptPartOmitted extends TranscriptPartOmittedVariant {
  kind: "omitted";
}

/** One piece of what the Builder did, in order. */
export type TranscriptPart =
  | TranscriptPartMessage
  | TranscriptPartCommand
  | TranscriptPartEdit
  | TranscriptPartOmitted;

/** Converts `TranscriptPart` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptPartSerializer = {
  parse(json: any, path = "$"): TranscriptPart {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "message":
        return {
          ...TranscriptPartMessageVariantSerializer.parse(json, path),
          kind: "message",
        };
      case "command":
        return {
          ...TranscriptPartCommandVariantSerializer.parse(json, path),
          kind: "command",
        };
      case "edit":
        return {
          ...TranscriptPartEditVariantSerializer.parse(json, path),
          kind: "edit",
        };
      case "omitted":
        return {
          ...TranscriptPartOmittedVariantSerializer.parse(json, path),
          kind: "omitted",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: TranscriptPart): any {
    switch (value.kind) {
      case "message":
        return {
          ...TranscriptPartMessageVariantSerializer.serialize(value),
          kind: "message",
        };
      case "command":
        return {
          ...TranscriptPartCommandVariantSerializer.serialize(value),
          kind: "command",
        };
      case "edit":
        return {
          ...TranscriptPartEditVariantSerializer.serialize(value),
          kind: "edit",
        };
      case "omitted":
        return {
          ...TranscriptPartOmittedVariantSerializer.serialize(value),
          kind: "omitted",
        };
      default:
        return value;
    }
  },
};
