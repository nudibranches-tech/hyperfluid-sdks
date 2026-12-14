// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** What the Preview's app answers about being framed: the page frames it unless these refuse. */
export interface PreviewFrameView {
  checkedAt: Date;
  /** Why it could not be asked. */
  error?: string | null | undefined;
  /** The `frame-ancestors` directive of its `Content-Security-Policy`, as sent. */
  frameAncestors?: string | null | undefined;
  /** The status `GET /` answered with; absent when it was not asked or not reached. */
  status?: number | null | undefined;
  /** The Preview's address, when it runs. */
  url?: string | null | undefined;
  /** The `X-Frame-Options` header, as sent. */
  xFrameOptions?: string | null | undefined;
}

/** Converts `PreviewFrameView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewFrameViewSerializer = {
  parse(json: any, path = "$"): PreviewFrameView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "checked_at",
        "error",
        "frame_ancestors",
        "status",
        "url",
        "x_frame_options",
      ]),
      checkedAt: decodeDateTime(json["checked_at"], path, "checked_at"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      frameAncestors:
        json["frame_ancestors"] != null
          ? decodeString(json["frame_ancestors"], path, "frame_ancestors")
          : json["frame_ancestors"],
      status:
        json["status"] != null
          ? decodeInteger(json["status"], path, "status")
          : json["status"],
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
      xFrameOptions:
        json["x_frame_options"] != null
          ? decodeString(json["x_frame_options"], path, "x_frame_options")
          : json["x_frame_options"],
    };
  },

  serialize(value: PreviewFrameView): any {
    return {
      ...extraProperties(value, [
        "checkedAt",
        "error",
        "frameAncestors",
        "status",
        "url",
        "xFrameOptions",
      ]),
      checked_at: value.checkedAt,
      error: value.error,
      frame_ancestors: value.frameAncestors,
      status: value.status,
      url: value.url,
      x_frame_options: value.xFrameOptions,
    };
  },
};
