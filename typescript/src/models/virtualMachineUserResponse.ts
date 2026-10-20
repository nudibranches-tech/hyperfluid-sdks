// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface VirtualMachineUserResponse {
  conditions?: unknown | undefined;
  createdAt: Date;
  /** The user has a generated password (readable through its credentials). */
  hasPassword: boolean;
  id: string;
  organizationId: string;
  phase?: string | null | undefined;
  slug: string;
  /** Secret-manager name of the SSH public key authorized on the account. */
  sshKeySecretName?: string | null | undefined;
  tags: string[];
  updatedAt: Date;
  username: string;
  virtualMachineId: string;
}

/** Converts `VirtualMachineUserResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineUserResponseSerializer = {
  parse(json: any, path = "$"): VirtualMachineUserResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "created_at",
        "has_password",
        "id",
        "organization_id",
        "phase",
        "slug",
        "ssh_key_secret_name",
        "tags",
        "updated_at",
        "username",
        "virtual_machine_id",
      ]),
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      hasPassword: decodeBoolean(json["has_password"], path, "has_password"),
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      slug: decodeString(json["slug"], path, "slug"),
      sshKeySecretName:
        json["ssh_key_secret_name"] != null
          ? decodeString(json["ssh_key_secret_name"], path, "ssh_key_secret_name")
          : json["ssh_key_secret_name"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      username: decodeString(json["username"], path, "username"),
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualMachineUserResponse): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "createdAt",
        "hasPassword",
        "id",
        "organizationId",
        "phase",
        "slug",
        "sshKeySecretName",
        "tags",
        "updatedAt",
        "username",
        "virtualMachineId",
      ]),
      conditions: value.conditions,
      created_at: value.createdAt,
      has_password: value.hasPassword,
      id: value.id,
      organization_id: value.organizationId,
      phase: value.phase,
      slug: value.slug,
      ssh_key_secret_name: value.sshKeySecretName,
      tags: value.tags,
      updated_at: value.updatedAt,
      username: value.username,
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
