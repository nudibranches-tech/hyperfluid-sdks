// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Helm Conversion repository registration (ADR-0072).
 * The actor is the enclosing request's `oauth_id`.
 */
export interface HelmConversionRepositoryRegisteredLog {
  cloneSecretId: string;
  defaultRef: string;
  harborId: string;
  repositoryId: string;
  /** `verified` or `unverified`; absent without a write secret. */
  tokenScope?: string | null | undefined;
  writeSecretId?: string | null | undefined;
}

/** Converts `HelmConversionRepositoryRegisteredLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRepositoryRegisteredLogSerializer = {
  parse(json: any, path = "$"): HelmConversionRepositoryRegisteredLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clone_secret_id",
        "default_ref",
        "harbor_id",
        "repository_id",
        "token_scope",
        "write_secret_id",
      ]),
      cloneSecretId: decodeString(json["clone_secret_id"], path, "clone_secret_id"),
      defaultRef: decodeString(json["default_ref"], path, "default_ref"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      tokenScope:
        json["token_scope"] != null
          ? decodeString(json["token_scope"], path, "token_scope")
          : json["token_scope"],
      writeSecretId:
        json["write_secret_id"] != null
          ? decodeString(json["write_secret_id"], path, "write_secret_id")
          : json["write_secret_id"],
    };
  },

  serialize(value: HelmConversionRepositoryRegisteredLog): any {
    return {
      ...extraProperties(value, [
        "cloneSecretId",
        "defaultRef",
        "harborId",
        "repositoryId",
        "tokenScope",
        "writeSecretId",
      ]),
      clone_secret_id: value.cloneSecretId,
      default_ref: value.defaultRef,
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
      token_scope: value.tokenScope,
      write_secret_id: value.writeSecretId,
    };
  },
};
