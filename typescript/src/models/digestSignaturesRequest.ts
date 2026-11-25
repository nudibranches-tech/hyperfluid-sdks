// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface DigestSignaturesRequest {
  /** Image manifest digests (`sha256:…`), at most 200. */
  digests: string[];
}

/** Converts `DigestSignaturesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DigestSignaturesRequestSerializer = {
  parse(json: any, path = "$"): DigestSignaturesRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["digests"]),
      digests: decodeList(
        json["digests"],
        path,
        "digests",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: DigestSignaturesRequest): any {
    return {
      ...extraProperties(value, ["digests"]),
      digests: value.digests,
    };
  },
};
