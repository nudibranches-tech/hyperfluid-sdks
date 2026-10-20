// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface SignComputeDockSshKeyResponse {
  /**
   * The signed OpenSSH user certificate (`ssh-...-cert-v01@openssh.com ...`),
   * to be written next to the caller's private key as `*-cert.pub`.
   */
  certificate: string;
  /**
   * The single principal the certificate is valid for — derived from the
   * authenticated caller, never from the request.
   */
  principal: string;
  /** Certificate lifetime in seconds (3h). The certificate cannot be renewed. */
  ttlSeconds: number;
}

/** Converts `SignComputeDockSshKeyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignComputeDockSshKeyResponseSerializer = {
  parse(json: any, path = "$"): SignComputeDockSshKeyResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["certificate", "principal", "ttl_seconds"]),
      certificate: decodeString(json["certificate"], path, "certificate"),
      principal: decodeString(json["principal"], path, "principal"),
      ttlSeconds: decodeInteger(json["ttl_seconds"], path, "ttl_seconds"),
    };
  },

  serialize(value: SignComputeDockSshKeyResponse): any {
    return {
      ...extraProperties(value, ["certificate", "principal", "ttlSeconds"]),
      certificate: value.certificate,
      principal: value.principal,
      ttl_seconds: value.ttlSeconds,
    };
  },
};
