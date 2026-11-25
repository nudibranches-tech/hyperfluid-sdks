// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Last run of a proxy's mirror warm-up. */
export interface MirrorRunResponse {
  imagesFailed: number;
  imagesOk: number;
  /** First failure of the run; absent when every image synced. */
  lastError?: string | null | undefined;
  lastRunAt: Date;
}

/** Converts `MirrorRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const MirrorRunResponseSerializer = {
  parse(json: any, path = "$"): MirrorRunResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "images_failed",
        "images_ok",
        "last_error",
        "last_run_at",
      ]),
      imagesFailed: decodeInteger(json["images_failed"], path, "images_failed"),
      imagesOk: decodeInteger(json["images_ok"], path, "images_ok"),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      lastRunAt: decodeDateTime(json["last_run_at"], path, "last_run_at"),
    };
  },

  serialize(value: MirrorRunResponse): any {
    return {
      ...extraProperties(value, ["imagesFailed", "imagesOk", "lastError", "lastRunAt"]),
      images_failed: value.imagesFailed,
      images_ok: value.imagesOk,
      last_error: value.lastError,
      last_run_at: value.lastRunAt,
    };
  },
};
