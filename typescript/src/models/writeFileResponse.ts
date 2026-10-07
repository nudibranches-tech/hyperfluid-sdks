// this file is @generated
import { extraProperties } from "../json.js";

export interface WriteFileResponse {
  /**
   * sha256 of the freshly written bytes — the client adopts it as its new
   * precondition token.
   */
  hash: string;
}

/** Converts `WriteFileResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WriteFileResponseSerializer = {
  parse(json: any): WriteFileResponse {
    return {
      ...extraProperties(json, ["hash"]),
      hash: json["hash"],
    };
  },

  serialize(value: WriteFileResponse): any {
    return {
      ...extraProperties(value, ["hash"]),
      hash: value.hash,
    };
  },
};
