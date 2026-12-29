// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface IssueTemporaryPasswordRequest {
  /**
   * A random name the client gives this password, no secret: it tells it from
   * another one of the same member, and gives up that one alone.
   */
  passwordId: string;
  /**
   * What PostgreSQL stores for the password, never the password:
   * `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt
   * of 16 bytes and 4096 to 100000 iterations.
   */
  scramVerifier: string;
  /**
   * How long it lasts. An hour when absent, or the organization's maximum
   * when that is less.
   */
  ttlSeconds?: number | null | undefined;
}

/** Converts `IssueTemporaryPasswordRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssueTemporaryPasswordRequestSerializer = {
  parse(json: any, path = "$"): IssueTemporaryPasswordRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["password_id", "scram_verifier", "ttl_seconds"]),
      passwordId: decodeString(json["password_id"], path, "password_id"),
      scramVerifier: decodeString(json["scram_verifier"], path, "scram_verifier"),
      ttlSeconds:
        json["ttl_seconds"] != null
          ? decodeInteger(json["ttl_seconds"], path, "ttl_seconds")
          : json["ttl_seconds"],
    };
  },

  serialize(value: IssueTemporaryPasswordRequest): any {
    return {
      ...extraProperties(value, ["passwordId", "scramVerifier", "ttlSeconds"]),
      password_id: value.passwordId,
      scram_verifier: value.scramVerifier,
      ttl_seconds: value.ttlSeconds,
    };
  },
};
