// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ModelFact, ModelFactSerializer } from "./modelFact.js";
import { type ResourceFact, ResourceFactSerializer } from "./resourceFact.js";
/** What one version of an app touches, as the rules read it. */
export interface VersionFacts {
  /**
   * The parts exposed on their public route, as the deploy wires them (`wiring.expose`): the
   * `web` parts of the version's `yggdrasil.yaml`. Reachable from outside the organization.
   */
  exposed?: string[] | undefined;
  models: ModelFact[];
  /**
   * The monthly ceiling of the app's model keys in Production, in credits (rounded up): the
   * only cost the platform knows of an app before it runs.
   */
  monthlyCredits: number;
  resources: ResourceFact[];
}

/** Converts `VersionFacts` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionFactsSerializer = {
  parse(json: any, path = "$"): VersionFacts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["exposed", "models", "monthly_credits", "resources"]),
      exposed:
        json["exposed"] != null
          ? decodeList(
              json["exposed"],
              path,
              "exposed",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      models: decodeList(
        json["models"],
        path,
        "models",
        (item: any, p: string, i: number) =>
          ModelFactSerializer.parse(item, decodePath(p, i))
      ),
      monthlyCredits: decodeInteger(json["monthly_credits"], path, "monthly_credits"),
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) =>
          ResourceFactSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VersionFacts): any {
    return {
      ...extraProperties(value, ["exposed", "models", "monthlyCredits", "resources"]),
      exposed: value.exposed,
      models: value.models.map((item: any) => ModelFactSerializer.serialize(item)),
      monthly_credits: value.monthlyCredits,
      resources: value.resources.map((item: any) =>
        ResourceFactSerializer.serialize(item)
      ),
    };
  },
};
