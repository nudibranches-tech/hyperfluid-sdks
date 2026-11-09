// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DecisionRunner, DecisionRunnerSerializer } from "./decisionRunner.js";
import { type DecisionSurface, DecisionSurfaceSerializer } from "./decisionSurface.js";
/**
 * Decision-specific serving options. Every field is an explicit override:
 * absent means "the platform resolves it at reconcile".
 */
export interface DecisionServingConfig {
  runner?: DecisionRunner | null | undefined;
  /**
   * Pins the surfaces this serving exposes (e.g. `[chat-logprobs]` for a
   * guard model); absent means derived from the runtime and runner.
   */
  surfaces?: DecisionSurface[] | null | undefined;
}

/** Converts `DecisionServingConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionServingConfigSerializer = {
  parse(json: any, path = "$"): DecisionServingConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["runner", "surfaces"]),
      runner:
        json["runner"] != null
          ? DecisionRunnerSerializer.parse(json["runner"], decodePath(path, "runner"))
          : json["runner"],
      surfaces:
        json["surfaces"] != null
          ? decodeList(
              json["surfaces"],
              path,
              "surfaces",
              (item: any, p: string, i: number) =>
                DecisionSurfaceSerializer.parse(item, decodePath(p, i))
            )
          : json["surfaces"],
    };
  },

  serialize(value: DecisionServingConfig): any {
    return {
      ...extraProperties(value, ["runner", "surfaces"]),
      runner:
        value.runner != null
          ? DecisionRunnerSerializer.serialize(value.runner)
          : value.runner,
      surfaces:
        value.surfaces != null
          ? value.surfaces.map((item: any) => DecisionSurfaceSerializer.serialize(item))
          : value.surfaces,
    };
  },
};
