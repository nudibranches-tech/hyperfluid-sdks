// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ReplaceWorkstationScmCredentialRequest {
  scmSecretId: string;
}

/** Converts `ReplaceWorkstationScmCredentialRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReplaceWorkstationScmCredentialRequestSerializer = {
  parse(json: any, path = "$"): ReplaceWorkstationScmCredentialRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["scm_secret_id"]),
      scmSecretId: decodeString(json["scm_secret_id"], path, "scm_secret_id"),
    };
  },

  serialize(value: ReplaceWorkstationScmCredentialRequest): any {
    return {
      ...extraProperties(value, ["scmSecretId"]),
      scm_secret_id: value.scmSecretId,
    };
  },
};
