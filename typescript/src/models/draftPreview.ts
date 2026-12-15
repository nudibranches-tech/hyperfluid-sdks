// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in its Code
 * session while it works, framed through the session's preview
 * (`POST …/code/sessions/{id}/preview-authorize/{port}`, which only the session's owner, the
 * person who started the run, may open). Labelled a draft: only Staging and Production run images
 * the platform built.
 */
export interface DraftPreview {
  /** The caller's Builder session of the Change: the Code session of their active run. */
  codeSessionId: string;
  /**
   * The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
   * Builder keeps the app running.
   */
  port: number;
  /** The session's sandbox runs: the port can be asked whether it listens yet. */
  ready: boolean;
}

/** Converts `DraftPreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftPreviewSerializer = {
  parse(json: any, path = "$"): DraftPreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code_session_id", "port", "ready"]),
      codeSessionId: decodeString(json["code_session_id"], path, "code_session_id"),
      port: decodeInteger(json["port"], path, "port"),
      ready: decodeBoolean(json["ready"], path, "ready"),
    };
  },

  serialize(value: DraftPreview): any {
    return {
      ...extraProperties(value, ["codeSessionId", "port", "ready"]),
      code_session_id: value.codeSessionId,
      port: value.port,
      ready: value.ready,
    };
  },
};
