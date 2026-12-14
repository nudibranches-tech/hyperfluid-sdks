// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BuildTestState, BuildTestStateSerializer } from "./buildTestState.js";
/**
 * One test the `test` command ran. `item_keys` are the Spec items its name binds it to
 * (`test_e9_…` proves the Example `e9`, `test_r5_…` the Rule `r5`), resolved through the Spec
 * at the built commit when the Build is read.
 */
export interface BuildTest {
  /** How long it ran, when the report says (`--durations`). */
  durationMs?: number | null | undefined;
  itemKeys?: string[] | undefined;
  /** The line (from 1) of the Build's kept log that reports it. */
  logLine?: number | null | undefined;
  name: string;
  /**
   * What the report printed about it (the traceback and assertion of a failure), cut to
   * [`TEST_OUTPUT_MAX`].
   */
  output?: string | null | undefined;
  state: BuildTestState | (string & {});
}

/** Converts `BuildTest` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildTestSerializer = {
  parse(json: any, path = "$"): BuildTest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "duration_ms",
        "item_keys",
        "log_line",
        "name",
        "output",
        "state",
      ]),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      itemKeys:
        json["item_keys"] != null
          ? decodeList(
              json["item_keys"],
              path,
              "item_keys",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      logLine:
        json["log_line"] != null
          ? decodeInteger(json["log_line"], path, "log_line")
          : json["log_line"],
      name: decodeString(json["name"], path, "name"),
      output:
        json["output"] != null
          ? decodeString(json["output"], path, "output")
          : json["output"],
      state: BuildTestStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: BuildTest): any {
    return {
      ...extraProperties(value, [
        "durationMs",
        "itemKeys",
        "logLine",
        "name",
        "output",
        "state",
      ]),
      duration_ms: value.durationMs,
      item_keys: value.itemKeys,
      log_line: value.logLine,
      name: value.name,
      output: value.output,
      state: BuildTestStateSerializer.serialize(value.state),
    };
  },
};
