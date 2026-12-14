// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type UserPoolSpec, UserPoolSpecSerializer } from "./userPoolSpec.js";
import { type UserPoolStatus, UserPoolStatusSerializer } from "./userPoolStatus.js";

export interface UserPoolView {
  createdAt?: string | null | undefined;
  name: string;
  spec: UserPoolSpec;
  status?: UserPoolStatus | null | undefined;
}

/** Converts `UserPoolView` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolViewSerializer = {
  parse(json: any, path = "$"): UserPoolView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["created_at", "name", "spec", "status"]),
      createdAt:
        json["created_at"] != null
          ? decodeString(json["created_at"], path, "created_at")
          : json["created_at"],
      name: decodeString(json["name"], path, "name"),
      spec: UserPoolSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
      status:
        json["status"] != null
          ? UserPoolStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
    };
  },

  serialize(value: UserPoolView): any {
    return {
      ...extraProperties(value, ["createdAt", "name", "spec", "status"]),
      created_at: value.createdAt,
      name: value.name,
      spec: UserPoolSpecSerializer.serialize(value.spec),
      status:
        value.status != null
          ? UserPoolStatusSerializer.serialize(value.status)
          : value.status,
    };
  },
};
