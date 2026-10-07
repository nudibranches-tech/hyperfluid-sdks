// this file is @generated
import { extraProperties } from "../json.js";
import { type PreviewPort, PreviewPortSerializer } from "./previewPort.js";
import {
  type SkippedPreviewPort,
  SkippedPreviewPortSerializer,
} from "./skippedPreviewPort.js";
/**
 * Declared ports first, in their configured order, then detected-only ports
 * ascending. The picker defaults to the first entry, so this ordering is part
 * of the contract.
 */
export interface PreviewPortsResponse {
  ports: PreviewPort[];
  skipped: SkippedPreviewPort[];
}

/** Converts `PreviewPortsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewPortsResponseSerializer = {
  parse(json: any): PreviewPortsResponse {
    return {
      ...extraProperties(json, ["ports", "skipped"]),
      ports: json["ports"].map((item: any) => PreviewPortSerializer.parse(item)),
      skipped: json["skipped"].map((item: any) =>
        SkippedPreviewPortSerializer.parse(item)
      ),
    };
  },

  serialize(value: PreviewPortsResponse): any {
    return {
      ...extraProperties(value, ["ports", "skipped"]),
      ports: value.ports.map((item: any) => PreviewPortSerializer.serialize(item)),
      skipped: value.skipped.map((item: any) =>
        SkippedPreviewPortSerializer.serialize(item)
      ),
    };
  },
};
