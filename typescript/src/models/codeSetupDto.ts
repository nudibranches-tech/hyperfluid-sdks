// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodeSetupStateDto,
  CodeSetupStateDtoSerializer,
} from "./codeSetupStateDto.js";
/** The profile's setup script, run once per sandbox before the first prompt. */
export interface CodeSetupDto {
  message?: string | null | undefined;
  state: CodeSetupStateDto | (string & {});
}

/** Converts `CodeSetupDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSetupDtoSerializer = {
  parse(json: any, path = "$"): CodeSetupDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "state"]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      state: CodeSetupStateDtoSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: CodeSetupDto): any {
    return {
      ...extraProperties(value, ["message", "state"]),
      message: value.message,
      state: CodeSetupStateDtoSerializer.serialize(value.state),
    };
  },
};
