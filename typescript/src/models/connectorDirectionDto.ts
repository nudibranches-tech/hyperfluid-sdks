// this file is @generated
import { decodeString } from "../decode.js";

export const ConnectorDirectionDto = {
  Source: "source",
  Sink: "sink",
} as const;
export type ConnectorDirectionDto =
  (typeof ConnectorDirectionDto)[keyof typeof ConnectorDirectionDto];

/** Converts `ConnectorDirectionDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectorDirectionDtoSerializer = {
  parse(json: any, path = "$"): ConnectorDirectionDto {
    return decodeString(json, path) as ConnectorDirectionDto;
  },

  serialize(value: ConnectorDirectionDto | (string & {})): any {
    return value;
  },
};
