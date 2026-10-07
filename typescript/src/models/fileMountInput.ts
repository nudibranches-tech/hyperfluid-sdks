// this file is @generated
import { extraProperties } from "../json.js";
import {
  type FileMountSourceInput,
  FileMountSourceInputSerializer,
} from "./fileMountSourceInput.js";

export interface FileMountInput {
  /**
   * Octal file mode as a string (e.g. `"0644"`, `"0400"`). Optional — the
   * platform defaults to `0644` for inline files and `0400` for secret-backed
   * files.
   */
  mode?: string | null | undefined;
  /**
   * Absolute filesystem path inside the container, e.g.
   * `/etc/nginx/conf.d/site.conf`. Must start with `/`.
   */
  mountPath: string;
  source: FileMountSourceInput;
}

/** Converts `FileMountInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountInputSerializer = {
  parse(json: any): FileMountInput {
    return {
      ...extraProperties(json, ["mode", "mount_path", "source"]),
      mode: json["mode"],
      mountPath: json["mount_path"],
      source: FileMountSourceInputSerializer.parse(json["source"]),
    };
  },

  serialize(value: FileMountInput): any {
    return {
      ...extraProperties(value, ["mode", "mountPath", "source"]),
      mode: value.mode,
      mount_path: value.mountPath,
      source: FileMountSourceInputSerializer.serialize(value.source),
    };
  },
};
