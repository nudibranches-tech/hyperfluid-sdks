// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeFileStatus, CodeFileStatusSerializer } from "./codeFileStatus.js";
/** A file a comparison changed. */
export interface CodeFileChange {
  /** From the repository root. */
  path: string;
  status: CodeFileStatus | (string & {});
}

/** Converts `CodeFileChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeFileChangeSerializer = {
  parse(json: any, path = "$"): CodeFileChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "status"]),
      path: decodeString(json["path"], path, "path"),
      status: CodeFileStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: CodeFileChange): any {
    return {
      ...extraProperties(value, ["path", "status"]),
      path: value.path,
      status: CodeFileStatusSerializer.serialize(value.status),
    };
  },
};
