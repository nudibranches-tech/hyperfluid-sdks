// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type RenderStatus, RenderStatusSerializer } from "./renderStatus.js";
/**
 * One render of a screen-state at one width. `status` absent: the capture holds no row for it
 * (shown "—", "not recorded").
 */
export interface DesignRender {
  domHash?: string | null | undefined;
  /** Why it was not rendered (`no_sign_in`, `no_fixture`, `not_found`, `no_path`). */
  reason?: string | null | undefined;
  status?: (RenderStatus | (string & {})) | null | undefined;
  /** Where the console streams it from, once captured. */
  url?: string | null | undefined;
  width: number;
}

/** Converts `DesignRender` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignRenderSerializer = {
  parse(json: any, path = "$"): DesignRender {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dom_hash", "reason", "status", "url", "width"]),
      domHash:
        json["dom_hash"] != null
          ? decodeString(json["dom_hash"], path, "dom_hash")
          : json["dom_hash"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      status:
        json["status"] != null
          ? RenderStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
      width: decodeInteger(json["width"], path, "width"),
    };
  },

  serialize(value: DesignRender): any {
    return {
      ...extraProperties(value, ["domHash", "reason", "status", "url", "width"]),
      dom_hash: value.domHash,
      reason: value.reason,
      status:
        value.status != null
          ? RenderStatusSerializer.serialize(value.status)
          : value.status,
      url: value.url,
      width: value.width,
    };
  },
};
