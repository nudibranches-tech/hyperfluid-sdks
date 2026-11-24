// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TraceKind, TraceKindSerializer } from "./traceKind.js";

export interface TraceStep {
  description: string;
  file: string;
  kind: TraceKind | (string & {});
  line: number;
  scope: string;
}

/** Converts `TraceStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const TraceStepSerializer = {
  parse(json: any, path = "$"): TraceStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "file", "kind", "line", "scope"]),
      description: decodeString(json["description"], path, "description"),
      file: decodeString(json["file"], path, "file"),
      kind: TraceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      line: decodeInteger(json["line"], path, "line"),
      scope: decodeString(json["scope"], path, "scope"),
    };
  },

  serialize(value: TraceStep): any {
    return {
      ...extraProperties(value, ["description", "file", "kind", "line", "scope"]),
      description: value.description,
      file: value.file,
      kind: TraceKindSerializer.serialize(value.kind),
      line: value.line,
      scope: value.scope,
    };
  },
};
