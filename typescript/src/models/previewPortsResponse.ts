// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): PreviewPortsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ports", "skipped"]),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        PreviewPortSerializer.parse(item, decodePath(p, i))
      ),
      skipped: decodeList(
        json["skipped"],
        path,
        "skipped",
        (item: any, p: string, i: number) =>
          SkippedPreviewPortSerializer.parse(item, decodePath(p, i))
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
