// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ConnectionPreset, ConnectionPresetSerializer } from "./connectionPreset.js";

export interface OrganizationConnection {
  clientId: string;
  displayName: string;
  issuerUrl?: string | null | undefined;
  preset: ConnectionPreset | (string & {});
}

/** Converts `OrganizationConnection` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationConnectionSerializer = {
  parse(json: any, path = "$"): OrganizationConnection {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client_id", "display_name", "issuer_url", "preset"]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      issuerUrl:
        json["issuer_url"] != null
          ? decodeString(json["issuer_url"], path, "issuer_url")
          : json["issuer_url"],
      preset: ConnectionPresetSerializer.parse(
        json["preset"],
        decodePath(path, "preset")
      ),
    };
  },

  serialize(value: OrganizationConnection): any {
    return {
      ...extraProperties(value, ["clientId", "displayName", "issuerUrl", "preset"]),
      client_id: value.clientId,
      display_name: value.displayName,
      issuer_url: value.issuerUrl,
      preset: ConnectionPresetSerializer.serialize(value.preset),
    };
  },
};
