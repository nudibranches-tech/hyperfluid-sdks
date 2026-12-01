// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RequestPayload, RequestPayloadSerializer } from "./requestPayload.js";

export interface CreateAccessRequestBody {
  /**
   * Why the access is needed, 1 to 2000 characters. Shown to the approvers
   * in the console; never copied into an email or the audit log.
   */
  justification: string;
  payload: RequestPayload;
}

/** Converts `CreateAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAccessRequestBodySerializer = {
  parse(json: any, path = "$"): CreateAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["justification", "payload"]),
      justification: decodeString(json["justification"], path, "justification"),
      payload: RequestPayloadSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: CreateAccessRequestBody): any {
    return {
      ...extraProperties(value, ["justification", "payload"]),
      justification: value.justification,
      payload: RequestPayloadSerializer.serialize(value.payload),
    };
  },
};
