// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface HelmConversionRunStartedLog {
  cloneSecretId: string;
  deliver: boolean;
  /** `openCode` (`claudeCode` in entries written before it was retired). */
  engine: string;
  harborId: string;
  /** Absent for a run on a model of the organization's gateway, which holds no key. */
  inferenceKeySecretId?: string | null | undefined;
  repositoryId: string;
  runId: string;
  writeSecretId?: string | null | undefined;
}

/** Converts `HelmConversionRunStartedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunStartedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionRunStartedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clone_secret_id",
        "deliver",
        "engine",
        "harbor_id",
        "inference_key_secret_id",
        "repository_id",
        "run_id",
        "write_secret_id",
      ]),
      cloneSecretId: decodeString(json["clone_secret_id"], path, "clone_secret_id"),
      deliver: decodeBoolean(json["deliver"], path, "deliver"),
      engine: decodeString(json["engine"], path, "engine"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      inferenceKeySecretId:
        json["inference_key_secret_id"] != null
          ? decodeString(json["inference_key_secret_id"], path, "inference_key_secret_id")
          : json["inference_key_secret_id"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
      writeSecretId:
        json["write_secret_id"] != null
          ? decodeString(json["write_secret_id"], path, "write_secret_id")
          : json["write_secret_id"],
    };
  },

  serialize(value: HelmConversionRunStartedLog): any {
    return {
      ...extraProperties(value, [
        "cloneSecretId",
        "deliver",
        "engine",
        "harborId",
        "inferenceKeySecretId",
        "repositoryId",
        "runId",
        "writeSecretId",
      ]),
      clone_secret_id: value.cloneSecretId,
      deliver: value.deliver,
      engine: value.engine,
      harbor_id: value.harborId,
      inference_key_secret_id: value.inferenceKeySecretId,
      repository_id: value.repositoryId,
      run_id: value.runId,
      write_secret_id: value.writeSecretId,
    };
  },
};
