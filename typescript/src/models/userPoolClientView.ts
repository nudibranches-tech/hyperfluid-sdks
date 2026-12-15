// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type UserPoolClientSpec,
  UserPoolClientSpecSerializer,
} from "./userPoolClientSpec.js";
import {
  type UserPoolClientStatus,
  UserPoolClientStatusSerializer,
} from "./userPoolClientStatus.js";

export interface UserPoolClientView {
  name: string;
  /** The container app this client was created for, if any. */
  ownerApp?: string | null | undefined;
  spec: UserPoolClientSpec;
  status?: UserPoolClientStatus | null | undefined;
}

/** Converts `UserPoolClientView` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolClientViewSerializer = {
  parse(json: any, path = "$"): UserPoolClientView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "owner_app", "spec", "status"]),
      name: decodeString(json["name"], path, "name"),
      ownerApp:
        json["owner_app"] != null
          ? decodeString(json["owner_app"], path, "owner_app")
          : json["owner_app"],
      spec: UserPoolClientSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
      status:
        json["status"] != null
          ? UserPoolClientStatusSerializer.parse(
              json["status"],
              decodePath(path, "status")
            )
          : json["status"],
    };
  },

  serialize(value: UserPoolClientView): any {
    return {
      ...extraProperties(value, ["name", "ownerApp", "spec", "status"]),
      name: value.name,
      owner_app: value.ownerApp,
      spec: UserPoolClientSpecSerializer.serialize(value.spec),
      status:
        value.status != null
          ? UserPoolClientStatusSerializer.serialize(value.status)
          : value.status,
    };
  },
};
