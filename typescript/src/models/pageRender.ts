// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The render of a crawled page: `GET …/builds/{build_id}/renders/{screen}/default/{width}.png`. */
export interface PageRender {
  buildId: string;
  domHash?: string | null | undefined;
  /** The page's slot in the crawl (`p01`), the render's screen. */
  screen: string;
  width: number;
}

/** Converts `PageRender` values from (`parse`) and to (`serialize`) their JSON form. */
export const PageRenderSerializer = {
  parse(json: any, path = "$"): PageRender {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build_id", "dom_hash", "screen", "width"]),
      buildId: decodeString(json["build_id"], path, "build_id"),
      domHash:
        json["dom_hash"] != null
          ? decodeString(json["dom_hash"], path, "dom_hash")
          : json["dom_hash"],
      screen: decodeString(json["screen"], path, "screen"),
      width: decodeInteger(json["width"], path, "width"),
    };
  },

  serialize(value: PageRender): any {
    return {
      ...extraProperties(value, ["buildId", "domHash", "screen", "width"]),
      build_id: value.buildId,
      dom_hash: value.domHash,
      screen: value.screen,
      width: value.width,
    };
  },
};
