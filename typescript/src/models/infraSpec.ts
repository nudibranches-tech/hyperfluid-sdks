// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Resource, ResourceSerializer } from "./resource.js";

export interface InfraSpec {
  resources?: Resource[] | undefined;
}

/** Converts `InfraSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const InfraSpecSerializer = {
  parse(json: any, path = "$"): InfraSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resources"]),
      resources:
        json["resources"] != null
          ? decodeList(
              json["resources"],
              path,
              "resources",
              (item: any, p: string, i: number) =>
                ResourceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: InfraSpec): any {
    return {
      ...extraProperties(value, ["resources"]),
      resources:
        value.resources != null
          ? value.resources.map((item: any) => ResourceSerializer.serialize(item))
          : undefined,
    };
  },
};
