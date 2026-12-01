// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeSecretRefDto, CodeSecretRefDtoSerializer } from "./codeSecretRefDto.js";
/** An environment variable read from a secret; the value is never echoed. */
export interface CodeSecretVariableDto {
  name: string;
  secret: CodeSecretRefDto;
}

/** Converts `CodeSecretVariableDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSecretVariableDtoSerializer = {
  parse(json: any, path = "$"): CodeSecretVariableDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "secret"]),
      name: decodeString(json["name"], path, "name"),
      secret: CodeSecretRefDtoSerializer.parse(
        json["secret"],
        decodePath(path, "secret")
      ),
    };
  },

  serialize(value: CodeSecretVariableDto): any {
    return {
      ...extraProperties(value, ["name", "secret"]),
      name: value.name,
      secret: CodeSecretRefDtoSerializer.serialize(value.secret),
    };
  },
};
