// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/**
 * One previewable port. `declared` and `detected` are independent: a declared
 * port with nothing listening is still offered (the user may be about to start
 * the dev server), and a detected port nobody declared is offered too.
 */
export interface PreviewPort {
  /** In the workstation's `spec.preview.ports`. */
  declared: boolean;
  /**
   * Answering HTTP inside the pod right now, per `hf-ws-daemon`. Always
   * `false` when the daemon is unreachable — the console cannot tell "not
   * listening" from "cannot ask".
   */
  detected: boolean;
  port: number;
}

/** Converts `PreviewPort` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewPortSerializer = {
  parse(json: any, path = "$"): PreviewPort {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["declared", "detected", "port"]),
      declared: decodeBoolean(json["declared"], path, "declared"),
      detected: decodeBoolean(json["detected"], path, "detected"),
      port: decodeInteger(json["port"], path, "port"),
    };
  },

  serialize(value: PreviewPort): any {
    return {
      ...extraProperties(value, ["declared", "detected", "port"]),
      declared: value.declared,
      detected: value.detected,
      port: value.port,
    };
  },
};
