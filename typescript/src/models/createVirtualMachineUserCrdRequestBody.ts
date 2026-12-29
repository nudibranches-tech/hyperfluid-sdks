// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface CreateVirtualMachineUserCrdRequestBody {
  /** Generate a password for the account and store it in the secret manager. */
  generatePassword?: boolean | undefined;
  /**
   * Name of a plaintext secret holding the SSH public key to authorize on
   * the account.
   */
  sshPublicKeySecretName?: string | null | undefined;
  /** User-defined tags, under the platform tag rule. */
  tags?: string[] | undefined;
  /** Guest OS account name. Lowercase letters, digits, hyphens, underscores. */
  username: string;
}

/** Converts `CreateVirtualMachineUserCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVirtualMachineUserCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateVirtualMachineUserCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "generate_password",
        "ssh_public_key_secret_name",
        "tags",
        "username",
      ]),
      generatePassword:
        json["generate_password"] != null
          ? decodeBoolean(json["generate_password"], path, "generate_password")
          : undefined,
      sshPublicKeySecretName:
        json["ssh_public_key_secret_name"] != null
          ? decodeString(
              json["ssh_public_key_secret_name"],
              path,
              "ssh_public_key_secret_name"
            )
          : json["ssh_public_key_secret_name"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: CreateVirtualMachineUserCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "generatePassword",
        "sshPublicKeySecretName",
        "tags",
        "username",
      ]),
      generate_password: value.generatePassword,
      ssh_public_key_secret_name: value.sshPublicKeySecretName,
      tags: value.tags,
      username: value.username,
    };
  },
};
