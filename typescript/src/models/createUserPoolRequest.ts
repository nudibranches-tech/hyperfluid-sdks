// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type UserPoolSpec, UserPoolSpecSerializer } from "./userPoolSpec.js";

export interface CreateUserPoolRequest {
  /** Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40. */
  name: string;
  spec: UserPoolSpec;
}

/** Converts `CreateUserPoolRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateUserPoolRequestSerializer = {
  parse(json: any, path = "$"): CreateUserPoolRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "spec"]),
      name: decodeString(json["name"], path, "name"),
      spec: UserPoolSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
    };
  },

  serialize(value: CreateUserPoolRequest): any {
    return {
      ...extraProperties(value, ["name", "spec"]),
      name: value.name,
      spec: UserPoolSpecSerializer.serialize(value.spec),
    };
  },
};
