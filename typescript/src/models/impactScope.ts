// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EnvironmentRef, EnvironmentRefSerializer } from "./environmentRef.js";
/** Where the access would reach. */
export interface ImpactScope {
  environment?: EnvironmentRef | null | undefined;
  /** The whole organization, environments created later included. */
  everywhere: boolean;
  scopePath?: string | null | undefined;
}

/** Converts `ImpactScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImpactScopeSerializer = {
  parse(json: any, path = "$"): ImpactScope {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["environment", "everywhere", "scope_path"]),
      environment:
        json["environment"] != null
          ? EnvironmentRefSerializer.parse(
              json["environment"],
              decodePath(path, "environment")
            )
          : json["environment"],
      everywhere: decodeBoolean(json["everywhere"], path, "everywhere"),
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: ImpactScope): any {
    return {
      ...extraProperties(value, ["environment", "everywhere", "scopePath"]),
      environment:
        value.environment != null
          ? EnvironmentRefSerializer.serialize(value.environment)
          : value.environment,
      everywhere: value.everywhere,
      scope_path: value.scopePath,
    };
  },
};
