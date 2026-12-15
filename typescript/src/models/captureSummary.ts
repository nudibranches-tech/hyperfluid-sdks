// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CaptureMode, CaptureModeSerializer } from "./captureMode.js";
import { type CaptureStatus, CaptureStatusSerializer } from "./captureStatus.js";
/**
 * A Build's capture as the Build shows it (`BuildView.capture`): "Capture · 8 renders · 1
 * finding", "Capture failed", or "Not captured · <why>".
 */
export interface CaptureSummary {
  /** When the results were kept. */
  capturedAt?: Date | null | undefined;
  /** Why it failed or was not taken, in words. */
  error?: string | null | undefined;
  /** Check findings over every render. */
  findings: number;
  mode: CaptureMode | (string & {});
  /** Screen-states not rendered (no sign-in, no fixture, not found), each with its reason. */
  notCaptured: number;
  /** Renders taken. */
  renders: number;
  /** What the job said of itself (the commit status `yggdrasil/capture`). */
  report?: string | null | undefined;
  requestedAt: Date;
  /** Screens rendered. */
  screens: number;
  status: CaptureStatus | (string & {});
}

/** Converts `CaptureSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const CaptureSummarySerializer = {
  parse(json: any, path = "$"): CaptureSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "captured_at",
        "error",
        "findings",
        "mode",
        "not_captured",
        "renders",
        "report",
        "requested_at",
        "screens",
        "status",
      ]),
      capturedAt:
        json["captured_at"] != null
          ? decodeDateTime(json["captured_at"], path, "captured_at")
          : json["captured_at"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      findings: decodeInteger(json["findings"], path, "findings"),
      mode: CaptureModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      notCaptured: decodeInteger(json["not_captured"], path, "not_captured"),
      renders: decodeInteger(json["renders"], path, "renders"),
      report:
        json["report"] != null
          ? decodeString(json["report"], path, "report")
          : json["report"],
      requestedAt: decodeDateTime(json["requested_at"], path, "requested_at"),
      screens: decodeInteger(json["screens"], path, "screens"),
      status: CaptureStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: CaptureSummary): any {
    return {
      ...extraProperties(value, [
        "capturedAt",
        "error",
        "findings",
        "mode",
        "notCaptured",
        "renders",
        "report",
        "requestedAt",
        "screens",
        "status",
      ]),
      captured_at: value.capturedAt,
      error: value.error,
      findings: value.findings,
      mode: CaptureModeSerializer.serialize(value.mode),
      not_captured: value.notCaptured,
      renders: value.renders,
      report: value.report,
      requested_at: value.requestedAt,
      screens: value.screens,
      status: CaptureStatusSerializer.serialize(value.status),
    };
  },
};
