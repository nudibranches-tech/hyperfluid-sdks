// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type FileMountSourceResponse,
  FileMountSourceResponseSerializer,
} from "./fileMountSourceResponse.js";
/** A single file-mount entry returned as part of the CRD GET response. */
export interface FileMountResponse {
  /**
   * Octal file mode, e.g. `"0644"`. `None` means the platform default will
   * be used (`0644` for inline, `0400` for secret-backed).
   */
  mode?: string | null | undefined;
  /** Absolute filesystem path inside the container. */
  mountPath: string;
  source: FileMountSourceResponse;
}

/** Converts `FileMountResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountResponseSerializer = {
  parse(json: any, path = "$"): FileMountResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mode", "mount_path", "source"]),
      mode:
        json["mode"] != null ? decodeString(json["mode"], path, "mode") : json["mode"],
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      source: FileMountSourceResponseSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: FileMountResponse): any {
    return {
      ...extraProperties(value, ["mode", "mountPath", "source"]),
      mode: value.mode,
      mount_path: value.mountPath,
      source: FileMountSourceResponseSerializer.serialize(value.source),
    };
  },
};
