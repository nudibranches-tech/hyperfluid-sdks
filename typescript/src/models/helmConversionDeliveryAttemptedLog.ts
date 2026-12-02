// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Where a delivery goes: the same facts on the three delivery events. */
export interface HelmConversionDeliveryAttemptedLog {
  baseBranch: string;
  branch: string;
  harborId: string;
  remoteUrl: string;
  requester: string;
  runId: string;
  writeSecretId: string;
}

/** Converts `HelmConversionDeliveryAttemptedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionDeliveryAttemptedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionDeliveryAttemptedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "base_branch",
        "branch",
        "harbor_id",
        "remote_url",
        "requester",
        "run_id",
        "write_secret_id",
      ]),
      baseBranch: decodeString(json["base_branch"], path, "base_branch"),
      branch: decodeString(json["branch"], path, "branch"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      remoteUrl: decodeString(json["remote_url"], path, "remote_url"),
      requester: decodeString(json["requester"], path, "requester"),
      runId: decodeString(json["run_id"], path, "run_id"),
      writeSecretId: decodeString(json["write_secret_id"], path, "write_secret_id"),
    };
  },

  serialize(value: HelmConversionDeliveryAttemptedLog): any {
    return {
      ...extraProperties(value, [
        "baseBranch",
        "branch",
        "harborId",
        "remoteUrl",
        "requester",
        "runId",
        "writeSecretId",
      ]),
      base_branch: value.baseBranch,
      branch: value.branch,
      harbor_id: value.harborId,
      remote_url: value.remoteUrl,
      requester: value.requester,
      run_id: value.runId,
      write_secret_id: value.writeSecretId,
    };
  },
};
