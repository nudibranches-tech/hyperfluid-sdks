// this file is @generated
import { decodeString } from "../decode.js";

export const FlinkDeploymentAction = {
  Suspend: "suspend",
  Resume: "resume",
  Restart: "restart",
  UpgradeVersion: "upgrade_version",
} as const;
export type FlinkDeploymentAction =
  (typeof FlinkDeploymentAction)[keyof typeof FlinkDeploymentAction];

/** Converts `FlinkDeploymentAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkDeploymentActionSerializer = {
  parse(json: any, path = "$"): FlinkDeploymentAction {
    return decodeString(json, path) as FlinkDeploymentAction;
  },

  serialize(value: FlinkDeploymentAction | (string & {})): any {
    return value;
  },
};
