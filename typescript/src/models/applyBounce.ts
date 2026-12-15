// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BounceCode, BounceCodeSerializer } from "./bounceCode.js";
/** An apply sent back: why, in plain words, and the head it was at. */
export interface ApplyBounce {
  code: BounceCode | (string & {});
  headSha: string;
  message: string;
}

/** Converts `ApplyBounce` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyBounceSerializer = {
  parse(json: any, path = "$"): ApplyBounce {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "head_sha", "message"]),
      code: BounceCodeSerializer.parse(json["code"], decodePath(path, "code")),
      headSha: decodeString(json["head_sha"], path, "head_sha"),
      message: decodeString(json["message"], path, "message"),
    };
  },

  serialize(value: ApplyBounce): any {
    return {
      ...extraProperties(value, ["code", "headSha", "message"]),
      code: BounceCodeSerializer.serialize(value.code),
      head_sha: value.headSha,
      message: value.message,
    };
  },
};
