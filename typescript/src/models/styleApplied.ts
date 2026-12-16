// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
/**
 * What `POST …/style/apply` answers: the Change that carries the Style (201), or the open one
 * of the same version (200, `created: false`).
 */
export interface StyleApplied {
  /** The Build queued for the Change's head; `None` for an open Change that already had one. */
  buildId?: string | null | undefined;
  change: ChangeRef;
  created: boolean;
  /** The product was on Yggdrasil UI 1.0 and moves to 1.1 in the same Change. */
  uiUpgraded: boolean;
  version: number;
}

/** Converts `StyleApplied` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleAppliedSerializer = {
  parse(json: any, path = "$"): StyleApplied {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build_id",
        "change",
        "created",
        "ui_upgraded",
        "version",
      ]),
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      change: ChangeRefSerializer.parse(json["change"], decodePath(path, "change")),
      created: decodeBoolean(json["created"], path, "created"),
      uiUpgraded: decodeBoolean(json["ui_upgraded"], path, "ui_upgraded"),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: StyleApplied): any {
    return {
      ...extraProperties(value, [
        "buildId",
        "change",
        "created",
        "uiUpgraded",
        "version",
      ]),
      build_id: value.buildId,
      change: ChangeRefSerializer.serialize(value.change),
      created: value.created,
      ui_upgraded: value.uiUpgraded,
      version: value.version,
    };
  },
};
