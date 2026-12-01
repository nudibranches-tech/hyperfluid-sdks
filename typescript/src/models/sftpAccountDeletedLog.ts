// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An SFTP account, its identity and its grants were deleted. */
export interface SftpAccountDeletedLog {
  accountId: string;
  actor: string;
  harborId: string;
  login: string;
  organizationId: string;
}

/** Converts `SftpAccountDeletedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccountDeletedLogSerializer = {
  parse(json: any, path = "$"): SftpAccountDeletedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "account_id",
        "actor",
        "harbor_id",
        "login",
        "organization_id",
      ]),
      accountId: decodeString(json["account_id"], path, "account_id"),
      actor: decodeString(json["actor"], path, "actor"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      login: decodeString(json["login"], path, "login"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: SftpAccountDeletedLog): any {
    return {
      ...extraProperties(value, [
        "accountId",
        "actor",
        "harborId",
        "login",
        "organizationId",
      ]),
      account_id: value.accountId,
      actor: value.actor,
      harbor_id: value.harborId,
      login: value.login,
      organization_id: value.organizationId,
    };
  },
};
