// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ConnectionPreset, ConnectionPresetSerializer } from "./connectionPreset.js";

export interface PoolConnectionSpec {
  /** `HyperfluidOrganization` only: groups allowed in. Empty = every member. */
  allowedGroups?: string[] | undefined;
  /** Not used by `HyperfluidOrganization`, whose client the operator manages. */
  clientId?: string | null | undefined;
  /**
   * Secret Manager secret of the organization holding the client secret,
   * resolved by the operator like a container app's env secret reference.
   */
  clientSecretName?: string | null | undefined;
  /** Label of the sign-in button. Absent = the preset's name. */
  displayName?: string | null | undefined;
  /** Required for `Oidc`; ignored by presets with a fixed issuer. */
  issuerUrl?: string | null | undefined;
  /** Stable identifier, part of the callback URL registered at the provider. */
  name: string;
  preset: ConnectionPreset;
  /** Space-separated scopes. Absent = the preset's scopes. */
  scopes?: string | null | undefined;
}

/** Converts `PoolConnectionSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const PoolConnectionSpecSerializer = {
  parse(json: any, path = "$"): PoolConnectionSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowedGroups",
        "clientId",
        "clientSecretName",
        "displayName",
        "issuerUrl",
        "name",
        "preset",
        "scopes",
      ]),
      allowedGroups:
        json["allowedGroups"] != null
          ? decodeList(
              json["allowedGroups"],
              path,
              "allowedGroups",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      clientId:
        json["clientId"] != null
          ? decodeString(json["clientId"], path, "clientId")
          : json["clientId"],
      clientSecretName:
        json["clientSecretName"] != null
          ? decodeString(json["clientSecretName"], path, "clientSecretName")
          : json["clientSecretName"],
      displayName:
        json["displayName"] != null
          ? decodeString(json["displayName"], path, "displayName")
          : json["displayName"],
      issuerUrl:
        json["issuerUrl"] != null
          ? decodeString(json["issuerUrl"], path, "issuerUrl")
          : json["issuerUrl"],
      name: decodeString(json["name"], path, "name"),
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

  serialize(value: PoolConnectionSpec): any {
    return {
      ...extraProperties(value, [
        "allowedGroups",
        "clientId",
        "clientSecretName",
        "displayName",
        "issuerUrl",
        "name",
        "preset",
        "scopes",
      ]),
      allowedGroups: value.allowedGroups,
      clientId: value.clientId,
      clientSecretName: value.clientSecretName,
      displayName: value.displayName,
      issuerUrl: value.issuerUrl,
      name: value.name,
      preset: ConnectionPresetSerializer.serialize(value.preset),
      scopes: value.scopes,
    };
  },
};
