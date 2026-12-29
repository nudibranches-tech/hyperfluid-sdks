// this file is @generated
import { decodeString } from "../decode.js";

export const StreamConnectorActionDto = {
  Pause: "pause",
  Resume: "resume",
  Stop: "stop",
  Restart: "restart",
  Resnapshot: "resnapshot",
} as const;
export type StreamConnectorActionDto =
  (typeof StreamConnectorActionDto)[keyof typeof StreamConnectorActionDto];

/** Converts `StreamConnectorActionDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorActionDtoSerializer = {
  parse(json: any, path = "$"): StreamConnectorActionDto {
    return decodeString(json, path) as StreamConnectorActionDto;
  },

  serialize(value: StreamConnectorActionDto | (string & {})): any {
    return value;
  },
};
