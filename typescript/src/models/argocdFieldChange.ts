// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** One field that differs between the live resource and Git. */
export interface ArgocdFieldChange {
  desired?: string | null | undefined;
  /** Only for Hyperfluid kinds; at most 200 characters. */
  live?: string | null | undefined;
  /**
   * Sanitized path segments (at most 100 characters, 32 deep), never a
   * joined string.
   */
  pathSegments: string[];
}

/** Converts `ArgocdFieldChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdFieldChangeSerializer = {
  parse(json: any, path = "$"): ArgocdFieldChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["desired", "live", "path_segments"]),
      desired:
        json["desired"] != null
          ? decodeString(json["desired"], path, "desired")
          : json["desired"],
      live:
        json["live"] != null ? decodeString(json["live"], path, "live") : json["live"],
      pathSegments: decodeList(
        json["path_segments"],
        path,
        "path_segments",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ArgocdFieldChange): any {
    return {
      ...extraProperties(value, ["desired", "live", "pathSegments"]),
      desired: value.desired,
      live: value.live,
      path_segments: value.pathSegments,
    };
  },
};
