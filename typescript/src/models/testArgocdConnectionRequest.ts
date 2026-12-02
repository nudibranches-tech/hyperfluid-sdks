// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A connection to test. Empty: the stored connection. Otherwise the fields
 * given replace the stored ones; the stored token is used only when the
 * address, root path and CA are those it was saved for.
 */
export interface TestArgocdConnectionRequest {
  caPem?: string | null | undefined;
  destinationServer?: string | null | undefined;
  project?: string | null | undefined;
  token?: string | null | undefined;
  url?: string | null | undefined;
}

/** Converts `TestArgocdConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestArgocdConnectionRequestSerializer = {
  parse(json: any, path = "$"): TestArgocdConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ca_pem",
        "destination_server",
        "project",
        "token",
        "url",
      ]),
      caPem:
        json["ca_pem"] != null
          ? decodeString(json["ca_pem"], path, "ca_pem")
          : json["ca_pem"],
      destinationServer:
        json["destination_server"] != null
          ? decodeString(json["destination_server"], path, "destination_server")
          : json["destination_server"],
      project:
        json["project"] != null
          ? decodeString(json["project"], path, "project")
          : json["project"],
      token:
        json["token"] != null
          ? decodeString(json["token"], path, "token")
          : json["token"],
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
    };
  },

  serialize(value: TestArgocdConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "caPem",
        "destinationServer",
        "project",
        "token",
        "url",
      ]),
      ca_pem: value.caPem,
      destination_server: value.destinationServer,
      project: value.project,
      token: value.token,
      url: value.url,
    };
  },
};
