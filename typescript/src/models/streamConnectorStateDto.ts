// this file is @generated
import { decodeString } from "../decode.js";

export const StreamConnectorStateDto = {
  Running: "running",
  Paused: "paused",
  Stopped: "stopped",
} as const;
export type StreamConnectorStateDto =
  (typeof StreamConnectorStateDto)[keyof typeof StreamConnectorStateDto];

/** Converts `StreamConnectorStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorStateDtoSerializer = {
  parse(json: any, path = "$"): StreamConnectorStateDto {
    return decodeString(json, path) as StreamConnectorStateDto;
  },

  serialize(value: StreamConnectorStateDto | (string & {})): any {
    return value;
  },
};
