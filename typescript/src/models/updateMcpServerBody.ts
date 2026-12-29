// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type McpServerChoices, McpServerChoicesSerializer } from "./mcpServerChoices.js";

export interface UpdateMcpServerBody {
  choices: McpServerChoices;
  /** `generation` of the server as it was read. Another one is a 409. */
  generation: number;
}

/** Converts `UpdateMcpServerBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateMcpServerBodySerializer = {
  parse(json: any, path = "$"): UpdateMcpServerBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["choices", "generation"]),
      choices: McpServerChoicesSerializer.parse(
        json["choices"],
        decodePath(path, "choices")
      ),
      generation: decodeInteger(json["generation"], path, "generation"),
    };
  },

  serialize(value: UpdateMcpServerBody): any {
    return {
      ...extraProperties(value, ["choices", "generation"]),
      choices: McpServerChoicesSerializer.serialize(value.choices),
      generation: value.generation,
    };
  },
};
