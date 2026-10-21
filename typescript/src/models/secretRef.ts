// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A Passe-Partout secret, addressed the way the secret store addresses one:
 * `organizations/{organization_id}/{secret_id}`.
 *
 * Deliberately not `hf_lib_domain_core::dev_workstations::crd::ScmSecretRef`,
 * which carries the same two fields for the agent's model key: that one is
 * named for source-control credentials, lives in the workstation module, and
 * derives neither `PartialEq` nor `ToSchema`, both of which this needs. Kept
 * structurally identical so the two can be merged if a neutral home appears.
 */
export interface SecretRef {
  organizationId: string;
  secretId: string;
}

/** Converts `SecretRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretRefSerializer = {
  parse(json: any, path = "$"): SecretRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "secret_id"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      secretId: decodeString(json["secret_id"], path, "secret_id"),
    };
  },

  serialize(value: SecretRef): any {
    return {
      ...extraProperties(value, ["organizationId", "secretId"]),
      organization_id: value.organizationId,
      secret_id: value.secretId,
    };
  },
};
