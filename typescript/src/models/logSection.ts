// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildStep, BuildStepSerializer } from "./buildStep.js";
/** Where a job's output sits in the Build's kept log. */
export interface LogSection {
  /** The first line (from 1) of the section. */
  line: number;
  /** How many lines it holds. */
  lines: number;
  /** The Part whose tests the section holds, in a Build of several Parts. */
  part?: string | null | undefined;
  step: BuildStep | (string & {});
}

/** Converts `LogSection` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogSectionSerializer = {
  parse(json: any, path = "$"): LogSection {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["line", "lines", "part", "step"]),
      line: decodeInteger(json["line"], path, "line"),
      lines: decodeInteger(json["lines"], path, "lines"),
      part:
        json["part"] != null ? decodeString(json["part"], path, "part") : json["part"],
      step: BuildStepSerializer.parse(json["step"], decodePath(path, "step")),
    };
  },

  serialize(value: LogSection): any {
    return {
      ...extraProperties(value, ["line", "lines", "part", "step"]),
      line: value.line,
      lines: value.lines,
      part: value.part,
      step: BuildStepSerializer.serialize(value.step),
    };
  },
};
