// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RequestChannel, RequestChannelSerializer } from "./requestChannel.js";
import { type RequestPayload, RequestPayloadSerializer } from "./requestPayload.js";

export interface CreateAccessRequestBody {
  channel?: RequestChannel | null | undefined;
  /**
   * Why the access is needed, 1 to 2000 characters. Shown to the approvers
   * in the console; never copied into an email or the audit log.
   */
  justification: string;
  /**
   * The console page the request was asked from, so the requester can be
   * sent back: a harbor-relative path of `[a-z0-9/_\-.$]`, at most 512
   * characters, with no scheme, no host and no `..`. One leading `/` is
   * dropped. Anything else is refused with 400.
   */
  originPath?: string | null | undefined;
  payload: RequestPayload;
}

/** Converts `CreateAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAccessRequestBodySerializer = {
  parse(json: any, path = "$"): CreateAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["channel", "justification", "origin_path", "payload"]),
      channel:
        json["channel"] != null
          ? RequestChannelSerializer.parse(json["channel"], decodePath(path, "channel"))
          : json["channel"],
      justification: decodeString(json["justification"], path, "justification"),
      originPath:
        json["origin_path"] != null
          ? decodeString(json["origin_path"], path, "origin_path")
          : json["origin_path"],
      payload: RequestPayloadSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: CreateAccessRequestBody): any {
    return {
      ...extraProperties(value, ["channel", "justification", "originPath", "payload"]),
      channel:
        value.channel != null
          ? RequestChannelSerializer.serialize(value.channel)
          : value.channel,
      justification: value.justification,
      origin_path: value.originPath,
      payload: RequestPayloadSerializer.serialize(value.payload),
    };
  },
};
