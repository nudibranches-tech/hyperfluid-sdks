// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AskedPermission, AskedPermissionSerializer } from "./askedPermission.js";

export interface FileCodeAccessAskRequest {
  /** The permissions asked for together, 1 to 10. */
  permissions: AskedPermission[];
  /** Why the agent needs them, shown to the owner. 1 to 2000 characters. */
  reason: string;
}

/** Converts `FileCodeAccessAskRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileCodeAccessAskRequestSerializer = {
  parse(json: any, path = "$"): FileCodeAccessAskRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["permissions", "reason"]),
      permissions: decodeList(
        json["permissions"],
        path,
        "permissions",
        (item: any, p: string, i: number) =>
          AskedPermissionSerializer.parse(item, decodePath(p, i))
      ),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: FileCodeAccessAskRequest): any {
    return {
      ...extraProperties(value, ["permissions", "reason"]),
      permissions: value.permissions.map((item: any) =>
        AskedPermissionSerializer.serialize(item)
      ),
      reason: value.reason,
    };
  },
};
