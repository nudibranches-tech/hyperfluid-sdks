// this file is @generated
import { extraProperties } from "../json.js";

export interface TestOciLoginRequestBody {
  password: string;
  /** Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`. */
  registryUrl: string;
  username: string;
}

/** Converts `TestOciLoginRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginRequestBodySerializer = {
  parse(json: any): TestOciLoginRequestBody {
    return {
      ...extraProperties(json, ["password", "registry_url", "username"]),
      password: json["password"],
      registryUrl: json["registry_url"],
      username: json["username"],
    };
  },

  serialize(value: TestOciLoginRequestBody): any {
    return {
      ...extraProperties(value, ["password", "registryUrl", "username"]),
      password: value.password,
      registry_url: value.registryUrl,
      username: value.username,
    };
  },
};
