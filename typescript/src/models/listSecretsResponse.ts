// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SecretMetadataResponse,
  SecretMetadataResponseSerializer,
} from "./secretMetadataResponse.js";

export interface ListSecretsResponse {
  /** Immediate sub-directory names under `current_path` (single-level listings only). */
  commonPrefixes?: string[] | undefined;
  /** The prefix the server used to compute this listing (echoed back for the UI). */
  currentPath: string;
  secrets: SecretMetadataResponse[];
  /** Total number of secrets matching the filter, ignoring pagination. */
  total: number;
}

/** Converts `ListSecretsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListSecretsResponseSerializer = {
  parse(json: any, path = "$"): ListSecretsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["common_prefixes", "current_path", "secrets", "total"]),
      commonPrefixes:
        json["common_prefixes"] != null
          ? decodeList(
              json["common_prefixes"],
              path,
              "common_prefixes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      currentPath: decodeString(json["current_path"], path, "current_path"),
      secrets: decodeList(
        json["secrets"],
        path,
        "secrets",
        (item: any, p: string, i: number) =>
          SecretMetadataResponseSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: ListSecretsResponse): any {
    return {
      ...extraProperties(value, ["commonPrefixes", "currentPath", "secrets", "total"]),
      common_prefixes: value.commonPrefixes,
      current_path: value.currentPath,
      secrets: value.secrets.map((item: any) =>
        SecretMetadataResponseSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
