// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** What the caller must do next to hold a usable preview capability. */
export interface AuthorizePreviewResponse {
  /**
   * `null` when previews live one label under the console host: the response
   * already carries the capability cookie, scoped to the console host, and
   * the browser sends it to the preview subdomain on its own.
   *
   * Non-null when the platform pins previews to a parent of their own. The
   * console origin cannot then set a cookie the preview host would receive,
   * so the capability is handed over instead: load this URL once (a
   * `fetch` is enough — nothing needs to be read from the response) and the
   * preview host answers with a **host-only** cookie. It is
   * protocol-relative (`//host/path`), because the console cannot see the
   * browser-facing scheme through the proxy chain; resolve it against the
   * document.
   *
   * Short-lived by design — spend it immediately.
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
