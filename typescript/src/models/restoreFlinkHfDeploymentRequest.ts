// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RestoreFlinkHfDeploymentRequest {
  savepointId: string;
}

/** Converts `RestoreFlinkHfDeploymentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RestoreFlinkHfDeploymentRequestSerializer = {
  parse(json: any, path = "$"): RestoreFlinkHfDeploymentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["savepoint_id"]),
      savepointId: decodeString(json["savepoint_id"], path, "savepoint_id"),
    };
  },

  serialize(value: RestoreFlinkHfDeploymentRequest): any {
    return {
      ...extraProperties(value, ["savepointId"]),
      savepoint_id: value.savepointId,
    };
  },
};
