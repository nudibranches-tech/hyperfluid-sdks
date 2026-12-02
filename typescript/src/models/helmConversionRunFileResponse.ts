// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionRunFileResponse {
  content: string;
  path: string;
  sha256: string;
}

/** Converts `HelmConversionRunFileResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunFileResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionRunFileResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "path", "sha256"]),
      content: decodeString(json["content"], path, "content"),
      path: decodeString(json["path"], path, "path"),
      sha256: decodeString(json["sha256"], path, "sha256"),
    };
  },

  serialize(value: HelmConversionRunFileResponse): any {
    return {
      ...extraProperties(value, ["content", "path", "sha256"]),
      content: value.content,
      path: value.path,
      sha256: value.sha256,
    };
  },
};
