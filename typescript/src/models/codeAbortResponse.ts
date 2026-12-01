// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type CodeQueuedMessage,
  CodeQueuedMessageSerializer,
} from "./codeQueuedMessage.js";
/** What a Stop answers. */
export interface CodeAbortResponse {
  returnedMessage?: CodeQueuedMessage | null | undefined;
}

/** Converts `CodeAbortResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeAbortResponseSerializer = {
  parse(json: any, path = "$"): CodeAbortResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["returned_message"]),
      returnedMessage:
        json["returned_message"] != null
          ? CodeQueuedMessageSerializer.parse(
              json["returned_message"],
              decodePath(path, "returned_message")
            )
          : json["returned_message"],
    };
  },

  serialize(value: CodeAbortResponse): any {
    return {
      ...extraProperties(value, ["returnedMessage"]),
      returned_message:
        value.returnedMessage != null
          ? CodeQueuedMessageSerializer.serialize(value.returnedMessage)
          : value.returnedMessage,
    };
  },
};
