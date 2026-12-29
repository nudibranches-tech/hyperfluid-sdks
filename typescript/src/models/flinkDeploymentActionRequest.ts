// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type FlinkDeploymentAction,
  FlinkDeploymentActionSerializer,
} from "./flinkDeploymentAction.js";

export interface FlinkDeploymentActionRequest {
  action: FlinkDeploymentAction;
}

/** Converts `FlinkDeploymentActionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkDeploymentActionRequestSerializer = {
  parse(json: any, path = "$"): FlinkDeploymentActionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action"]),
      action: FlinkDeploymentActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
    };
  },

  serialize(value: FlinkDeploymentActionRequest): any {
    return {
      ...extraProperties(value, ["action"]),
      action: FlinkDeploymentActionSerializer.serialize(value.action),
    };
  },
};
