// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamScmProvider,
  RedTeamScmProviderSerializer,
} from "./redTeamScmProvider.js";
/** `POST /repositories`. */
export interface RegisterHelmConversionRepositoryRequest {
  /**
   * The registrant attests the organization may convert this repository.
   * Must be `true`; recorded in the audit log.
   */
  attestation: boolean;
  /**
   * An organization-scoped `scm_credential` secret that reads the
   * repository.
   */
  cloneSecretId: string;
  /**
   * The branch a conversion starts from and a pull request targets. A
   * branch name, never a commit.
   */
  defaultRef: string;
  provider: RedTeamScmProvider;
  /**
   * The clone URL: `https://...` with no userinfo, query or fragment
   * (`http://` only for the in-cluster forge).
   */
  url: string;
  /**
   * An organization-scoped `scm_credential` secret that may push one branch
   * and open a pull request. It is bound to this repository's URL, must
   * reach this repository only, and is never used until the repository's
   * pull-request consent is given.
   */
  writeSecretId?: string | null | undefined;
}

/** Converts `RegisterHelmConversionRepositoryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterHelmConversionRepositoryRequestSerializer = {
  parse(json: any, path = "$"): RegisterHelmConversionRepositoryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attestation",
        "clone_secret_id",
        "default_ref",
        "provider",
        "url",
        "write_secret_id",
      ]),
      attestation: decodeBoolean(json["attestation"], path, "attestation"),
      cloneSecretId: decodeString(json["clone_secret_id"], path, "clone_secret_id"),
      defaultRef: decodeString(json["default_ref"], path, "default_ref"),
      provider: RedTeamScmProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      url: decodeString(json["url"], path, "url"),
      writeSecretId:
        json["write_secret_id"] != null
          ? decodeString(json["write_secret_id"], path, "write_secret_id")
          : json["write_secret_id"],
    };
  },

  serialize(value: RegisterHelmConversionRepositoryRequest): any {
    return {
      ...extraProperties(value, [
        "attestation",
        "cloneSecretId",
        "defaultRef",
        "provider",
        "url",
        "writeSecretId",
      ]),
      attestation: value.attestation,
      clone_secret_id: value.cloneSecretId,
      default_ref: value.defaultRef,
      provider: RedTeamScmProviderSerializer.serialize(value.provider),
      url: value.url,
      write_secret_id: value.writeSecretId,
    };
  },
};
