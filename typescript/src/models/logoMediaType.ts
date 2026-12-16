// this file is @generated
import { decodeString } from "../decode.js";

export const LogoMediaType = {
  ImageSvgPlusXml: "image/svg+xml",
  ImagePng: "image/png",
} as const;
export type LogoMediaType = (typeof LogoMediaType)[keyof typeof LogoMediaType];

/** Converts `LogoMediaType` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogoMediaTypeSerializer = {
  parse(json: any, path = "$"): LogoMediaType {
    return decodeString(json, path) as LogoMediaType;
  },

  serialize(value: LogoMediaType | (string & {})): any {
    return value;
  },
};
