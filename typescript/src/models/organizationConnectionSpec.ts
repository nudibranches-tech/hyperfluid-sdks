// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ConnectionPreset, ConnectionPresetSerializer } from "./connectionPreset.js";

export interface OrganizationConnectionSpec {
  clientId: string;
  clientSecret: string;
  displayName: string;
  issuerUrl?: string | null | undefined;
  preset: ConnectionPreset;
  scopes?: string | null | undefined;
}

/** Converts `OrganizationConnectionSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationConnectionSpecSerializer = {
  parse(json: any, path = "$"): OrganizationConnectionSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "client_secret",
        "display_name",
        "issuer_url",
        "preset",
        "scopes",
      ]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret: decodeString(json["client_secret"], path, "client_secret"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      issuerUrl:
        json["issuer_url"] != null
          ? decodeString(json["issuer_url"], path, "issuer_url")
          : json["issuer_url"],
      preset: ConnectionPresetSerializer.parse(
        json["preset"],
        decodePath(path, "preset")
      ),
      scopes:
        json["scopes"] != null
          ? decodeString(json["scopes"], path, "scopes")
          : json["scopes"],
    };
  },

  serialize(value: OrganizationConnectionSpec): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "clientSecret",
        "displayName",
        "issuerUrl",
        "preset",
        "scopes",
      ]),
      client_id: value.clientId,
      client_secret: value.clientSecret,
      display_name: value.displayName,
      issuer_url: value.issuerUrl,
      preset: ConnectionPresetSerializer.serialize(value.preset),
      scopes: value.scopes,
    };
  },
};
