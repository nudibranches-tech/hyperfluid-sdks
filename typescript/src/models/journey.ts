// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type JourneyStep, JourneyStepSerializer } from "./journeyStep.js";
/** The ordered steps a Role takes through Needs and Screens (`j<n>`, shown J-n). */
export interface Journey {
  id: string;
  /** The Role id that takes it. */
  role: string;
  steps?: JourneyStep[] | undefined;
  title: string;
}

/** Converts `Journey` values from (`parse`) and to (`serialize`) their JSON form. */
export const JourneySerializer = {
  parse(json: any, path = "$"): Journey {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "role", "steps", "title"]),
      id: decodeString(json["id"], path, "id"),
      role: decodeString(json["role"], path, "role"),
      steps:
        json["steps"] != null
          ? decodeList(json["steps"], path, "steps", (item: any, p: string, i: number) =>
              JourneyStepSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: Journey): any {
    return {
      ...extraProperties(value, ["id", "role", "steps", "title"]),
      id: value.id,
      role: value.role,
      steps:
        value.steps != null
          ? value.steps.map((item: any) => JourneyStepSerializer.serialize(item))
          : undefined,
      title: value.title,
    };
  },
};
