// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** What the caller must do next to hold a usable preview capability. */
export interface AuthorizePreviewResponse {
  /**
   * `null` when previews live one label under the console host: the response
   * already carries the capability cookie, scoped to the console host, and
   * the browser sends it to the preview subdomain on its own.
   */
  handoffUrl?: string | null | undefined;
}

/** Converts `AuthorizePreviewResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuthorizePreviewResponseSerializer = {
  parse(json: any, path = "$"): AuthorizePreviewResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["handoff_url"]),
      handoffUrl:
        json["handoff_url"] != null
          ? decodeString(json["handoff_url"], path, "handoff_url")
          : json["handoff_url"],
    };
  },

  serialize(value: AuthorizePreviewResponse): any {
    return {
      ...extraProperties(value, ["handoffUrl"]),
      handoff_url: value.handoffUrl,
    };
  },
};
