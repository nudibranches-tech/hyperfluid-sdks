// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A listening port the daemon deliberately did not offer. Diagnostics for the
 * UI ("bound to 127.0.0.1 only" / "does not speak HTTP"); never previewable.
 */
export interface SkippedPreviewPort {
  port: number;
  /**
   * `loopback_only` | `not_http` today, free-form by contract: render an
   * unrecognised value with a default branch rather than assuming a closed
   * set (a pod keeps the daemon image it was created with).
   */
  reason: string;
}

/** Converts `SkippedPreviewPort` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkippedPreviewPortSerializer = {
  parse(json: any): SkippedPreviewPort {
    return {
      ...extraProperties(json, ["port", "reason"]),
      port: json["port"],
      reason: json["reason"],
    };
  },

  serialize(value: SkippedPreviewPort): any {
    return {
      ...extraProperties(value, ["port", "reason"]),
      port: value.port,
      reason: value.reason,
    };
  },
};
