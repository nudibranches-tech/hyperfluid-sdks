// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type ContrastPair, ContrastPairSerializer } from "./contrastPair.js";
import { type ContrastReport, ContrastReportSerializer } from "./contrastReport.js";
import { type FontOption, FontOptionSerializer } from "./fontOption.js";
import { type StyleDefaults, StyleDefaultsSerializer } from "./styleDefaults.js";
import { type StyleDraft, StyleDraftSerializer } from "./styleDraft.js";
import { type StyleEditors, StyleEditorsSerializer } from "./styleEditors.js";
import {
  type StyleVersionSummary,
  StyleVersionSummarySerializer,
} from "./styleVersionSummary.js";
/** The Style of a catalog. `revision` 0 means no row yet: the first write creates it. */
export interface CatalogStyle {
  canEditStyle: boolean;
  canNameEditors: boolean;
  contrast: ContrastReport;
  contrastPairs: ContrastPair[];
  defaults: StyleDefaults;
  draft?: StyleDraft | null | undefined;
  editors: StyleEditors;
  fonts: FontOption[];
  published?: StyleVersionSummary | null | undefined;
  revision: number;
}

/** Converts `CatalogStyle` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogStyleSerializer = {
  parse(json: any, path = "$"): CatalogStyle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_edit_style",
        "can_name_editors",
        "contrast",
        "contrast_pairs",
        "defaults",
        "draft",
        "editors",
        "fonts",
        "published",
        "revision",
      ]),
      canEditStyle: decodeBoolean(json["can_edit_style"], path, "can_edit_style"),
      canNameEditors: decodeBoolean(json["can_name_editors"], path, "can_name_editors"),
      contrast: ContrastReportSerializer.parse(
        json["contrast"],
        decodePath(path, "contrast")
      ),
      contrastPairs: decodeList(
        json["contrast_pairs"],
        path,
        "contrast_pairs",
        (item: any, p: string, i: number) =>
          ContrastPairSerializer.parse(item, decodePath(p, i))
      ),
      defaults: StyleDefaultsSerializer.parse(
        json["defaults"],
        decodePath(path, "defaults")
      ),
      draft:
        json["draft"] != null
          ? StyleDraftSerializer.parse(json["draft"], decodePath(path, "draft"))
          : json["draft"],
      editors: StyleEditorsSerializer.parse(json["editors"], decodePath(path, "editors")),
      fonts: decodeList(json["fonts"], path, "fonts", (item: any, p: string, i: number) =>
        FontOptionSerializer.parse(item, decodePath(p, i))
      ),
      published:
        json["published"] != null
          ? StyleVersionSummarySerializer.parse(
              json["published"],
              decodePath(path, "published")
            )
          : json["published"],
      revision: decodeInteger(json["revision"], path, "revision"),
    };
  },

  serialize(value: CatalogStyle): any {
    return {
      ...extraProperties(value, [
        "canEditStyle",
        "canNameEditors",
        "contrast",
        "contrastPairs",
        "defaults",
        "draft",
        "editors",
        "fonts",
        "published",
        "revision",
      ]),
      can_edit_style: value.canEditStyle,
      can_name_editors: value.canNameEditors,
      contrast: ContrastReportSerializer.serialize(value.contrast),
      contrast_pairs: value.contrastPairs.map((item: any) =>
        ContrastPairSerializer.serialize(item)
      ),
      defaults: StyleDefaultsSerializer.serialize(value.defaults),
      draft:
        value.draft != null ? StyleDraftSerializer.serialize(value.draft) : value.draft,
      editors: StyleEditorsSerializer.serialize(value.editors),
      fonts: value.fonts.map((item: any) => FontOptionSerializer.serialize(item)),
      published:
        value.published != null
          ? StyleVersionSummarySerializer.serialize(value.published)
          : value.published,
      revision: value.revision,
    };
  },
};
