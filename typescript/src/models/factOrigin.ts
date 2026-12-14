// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type FactSource, FactSourceSerializer } from "./factSource.js";
/** Where a fact comes from: a file and its line, a release, the template, the platform. */
export interface FactOrigin {
  /** The template's name, or the release's number. */
  detail?: string | null | undefined;
  /** 1-based. */
  line?: number | null | undefined;
  /** From the repository root. */
  path?: string | null | undefined;
  source: FactSource | (string & {});
}

/** Converts `FactOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const FactOriginSerializer = {
  parse(json: any, path = "$"): FactOrigin {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["detail", "line", "path", "source"]),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      line:
        json["line"] != null ? decodeInteger(json["line"], path, "line") : json["line"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      source: FactSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: FactOrigin): any {
    return {
      ...extraProperties(value, ["detail", "line", "path", "source"]),
      detail: value.detail,
      line: value.line,
      path: value.path,
      source: FactSourceSerializer.serialize(value.source),
    };
  },
};
