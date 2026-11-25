// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/** The status of one digest, for the registry and workload views. */
export interface DigestSignature {
  digest: string;
  signed: boolean;
  signers: string[];
}

/** Converts `DigestSignature` values from (`parse`) and to (`serialize`) their JSON form. */
export const DigestSignatureSerializer = {
  parse(json: any, path = "$"): DigestSignature {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["digest", "signed", "signers"]),
      digest: decodeString(json["digest"], path, "digest"),
      signed: decodeBoolean(json["signed"], path, "signed"),
      signers: decodeList(
        json["signers"],
        path,
        "signers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: DigestSignature): any {
    return {
      ...extraProperties(value, ["digest", "signed", "signers"]),
      digest: value.digest,
      signed: value.signed,
      signers: value.signers,
    };
  },
};
