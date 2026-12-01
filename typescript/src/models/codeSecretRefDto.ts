// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodeSecretScopeDto,
  CodeSecretScopeDtoSerializer,
} from "./codeSecretScopeDto.js";
/** A secret of the organization's secret manager, by name. */
export interface CodeSecretRefDto {
  name: string;
  scope?: CodeSecretScopeDto | null | undefined;
}

/** Converts `CodeSecretRefDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSecretRefDtoSerializer = {
  parse(json: any, path = "$"): CodeSecretRefDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "scope"]),
      name: decodeString(json["name"], path, "name"),
      scope:
        json["scope"] != null
          ? CodeSecretScopeDtoSerializer.parse(json["scope"], decodePath(path, "scope"))
          : json["scope"],
    };
  },

  serialize(value: CodeSecretRefDto): any {
    return {
      ...extraProperties(value, ["name", "scope"]),
      name: value.name,
      scope:
        value.scope != null
          ? CodeSecretScopeDtoSerializer.serialize(value.scope)
          : value.scope,
    };
  },
};
