// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The script this console serves, for the snippet. Paths are relative to the
 * console's own origin.
 */
export interface AiAgentWidgetScript {
  /** The content id in `pinned_path` (16 hex characters of the bundle's sha256). */
  build: string;
  /** `/widget/v1/agent.js`: follows fixes. */
  floatingPath: string;
  /** `sha384-…`, the `integrity` attribute of the pinned tag. */
  integrity: string;
  /**
   * `/widget/v<version>/<build>/agent.js`: immutable, for the SRI form. Content
   * addressed: a new build is a new path, and this console serves only its own
   * build, so a pinned tag must be copied again after a console upgrade. The
   * floating path is the default to offer.
   */
  pinnedPath: string;
  version: string;
}

/** Converts `AiAgentWidgetScript` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentWidgetScriptSerializer = {
  parse(json: any, path = "$"): AiAgentWidgetScript {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build",
        "floating_path",
        "integrity",
        "pinned_path",
        "version",
      ]),
      build: decodeString(json["build"], path, "build"),
      floatingPath: decodeString(json["floating_path"], path, "floating_path"),
      integrity: decodeString(json["integrity"], path, "integrity"),
      pinnedPath: decodeString(json["pinned_path"], path, "pinned_path"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: AiAgentWidgetScript): any {
    return {
      ...extraProperties(value, [
        "build",
        "floatingPath",
        "integrity",
        "pinnedPath",
        "version",
      ]),
      build: value.build,
      floating_path: value.floatingPath,
      integrity: value.integrity,
      pinned_path: value.pinnedPath,
      version: value.version,
    };
  },
};
