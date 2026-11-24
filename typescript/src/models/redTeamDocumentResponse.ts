// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DocumentKind, DocumentKindSerializer } from "./documentKind.js";

export interface RedTeamDocumentResponse {
  /**
   * The scrubbed document. Markdown for the rendered kinds, JSON text for
   * the raw kinds; render as untrusted text.
   */
  body: string;
  bytes: number;
  kind: DocumentKind | (string & {});
  runId: string;
  sha256: string;
}

/** Converts `RedTeamDocumentResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamDocumentResponseSerializer = {
  parse(json: any, path = "$"): RedTeamDocumentResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "bytes", "kind", "run_id", "sha256"]),
      body: decodeString(json["body"], path, "body"),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      kind: DocumentKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      runId: decodeString(json["run_id"], path, "run_id"),
      sha256: decodeString(json["sha256"], path, "sha256"),
    };
  },

  serialize(value: RedTeamDocumentResponse): any {
    return {
      ...extraProperties(value, ["body", "bytes", "kind", "runId", "sha256"]),
      body: value.body,
      bytes: value.bytes,
      kind: DocumentKindSerializer.serialize(value.kind),
      run_id: value.runId,
      sha256: value.sha256,
    };
  },
};
