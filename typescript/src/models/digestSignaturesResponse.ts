// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DigestSignature, DigestSignatureSerializer } from "./digestSignature.js";

export interface DigestSignaturesResponse {
  signatures: DigestSignature[];
}

/** Converts `DigestSignaturesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DigestSignaturesResponseSerializer = {
  parse(json: any, path = "$"): DigestSignaturesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["signatures"]),
      signatures: decodeList(
        json["signatures"],
        path,
        "signatures",
        (item: any, p: string, i: number) =>
          DigestSignatureSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: DigestSignaturesResponse): any {
    return {
      ...extraProperties(value, ["signatures"]),
      signatures: value.signatures.map((item: any) =>
        DigestSignatureSerializer.serialize(item)
      ),
    };
  },
};
