// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type StyleApplyRef, StyleApplyRefSerializer } from "./styleApplyRef.js";
/** Where a product stands against the catalog Style, read from its `main`. */
export interface ProductStyle {
  /** The version whose `theme.css` is on `main`, byte for byte (D5). */
  applied?: number | null | undefined;
  /** The newest published version. */
  latest?: number | null | undefined;
  openChange?: StyleApplyRef | null | undefined;
  /** `theme.css` is on `main` and is no published version (edited, or its header forged). */
  themeModified: boolean;
  /** The design system of the product, as `yggdrasil.yaml` names it (`yggdrasil-ui@1.1`). */
  uiVersion?: string | null | undefined;
}

/** Converts `ProductStyle` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductStyleSerializer = {
  parse(json: any, path = "$"): ProductStyle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied",
        "latest",
        "open_change",
        "theme_modified",
        "ui_version",
      ]),
      applied:
        json["applied"] != null
          ? decodeInteger(json["applied"], path, "applied")
          : json["applied"],
      latest:
        json["latest"] != null
          ? decodeInteger(json["latest"], path, "latest")
          : json["latest"],
      openChange:
        json["open_change"] != null
          ? StyleApplyRefSerializer.parse(
              json["open_change"],
              decodePath(path, "open_change")
            )
          : json["open_change"],
      themeModified: decodeBoolean(json["theme_modified"], path, "theme_modified"),
      uiVersion:
        json["ui_version"] != null
          ? decodeString(json["ui_version"], path, "ui_version")
          : json["ui_version"],
    };
  },

  serialize(value: ProductStyle): any {
    return {
      ...extraProperties(value, [
        "applied",
        "latest",
        "openChange",
        "themeModified",
        "uiVersion",
      ]),
      applied: value.applied,
      latest: value.latest,
      open_change:
        value.openChange != null
          ? StyleApplyRefSerializer.serialize(value.openChange)
          : value.openChange,
      theme_modified: value.themeModified,
      ui_version: value.uiVersion,
    };
  },
};
