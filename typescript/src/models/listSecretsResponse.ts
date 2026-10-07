// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ListSecretsResponse {
    return {
      ...extraProperties(json, ["common_prefixes", "current_path", "secrets", "total"]),
      commonPrefixes: json["common_prefixes"],
      currentPath: json["current_path"],
      secrets: json["secrets"].map((item: any) =>
        SecretMetadataResponseSerializer.parse(item)
      ),
      total: json["total"],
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
