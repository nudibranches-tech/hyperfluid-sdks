// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdDeployedContainerApp {
  containerAppId?: string | null | undefined;
  name: string;
}

/** Converts `ArgocdDeployedContainerApp` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdDeployedContainerAppSerializer = {
  parse(json: any, path = "$"): ArgocdDeployedContainerApp {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["container_app_id", "name"]),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: ArgocdDeployedContainerApp): any {
    return {
      ...extraProperties(value, ["containerAppId", "name"]),
      container_app_id: value.containerAppId,
      name: value.name,
    };
  },
};
