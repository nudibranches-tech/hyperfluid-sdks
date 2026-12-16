// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ContrastReport, ContrastReportSerializer } from "./contrastReport.js";
import { type StyleLogoView, StyleLogoViewSerializer } from "./styleLogoView.js";
import { type StyleValues, StyleValuesSerializer } from "./styleValues.js";
import {
  type StyleVersionSummary,
  StyleVersionSummarySerializer,
} from "./styleVersionSummary.js";

export interface StyleVersion extends StyleVersionSummary {
  contrast: ContrastReport;
  logo?: StyleLogoView | null | undefined;
  uiVersion: string;
  values: StyleValues;
}

/** Converts `StyleVersion` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleVersionSerializer = {
  parse(json: any, path = "$"): StyleVersion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "contrast",
        "logo",
        "ui_version",
        "values",
        "note",
        "published_at",
        "published_by",
        "published_by_name",
        "theme_sha256",
        "version",
      ]),
      ...pickProperties(StyleVersionSummarySerializer.parse(json, path), [
        "note",
        "publishedAt",
        "publishedBy",
        "publishedByName",
        "themeSha256",
        "version",
      ]),
      contrast: ContrastReportSerializer.parse(
        json["contrast"],
        decodePath(path, "contrast")
      ),
      logo:
        json["logo"] != null
          ? StyleLogoViewSerializer.parse(json["logo"], decodePath(path, "logo"))
          : json["logo"],
      uiVersion: decodeString(json["ui_version"], path, "ui_version"),
      values: StyleValuesSerializer.parse(json["values"], decodePath(path, "values")),
    };
  },

  serialize(value: StyleVersion): any {
    return {
      ...extraProperties(value, [
        "contrast",
        "logo",
        "uiVersion",
        "values",
        "note",
        "publishedAt",
        "publishedBy",
        "publishedByName",
        "themeSha256",
        "version",
      ]),
      ...pickProperties(StyleVersionSummarySerializer.serialize(value), [
        "note",
        "published_at",
        "published_by",
        "published_by_name",
        "theme_sha256",
        "version",
      ]),
      contrast: ContrastReportSerializer.serialize(value.contrast),
      logo:
        value.logo != null ? StyleLogoViewSerializer.serialize(value.logo) : value.logo,
      ui_version: value.uiVersion,
      values: StyleValuesSerializer.serialize(value.values),
    };
  },
};
