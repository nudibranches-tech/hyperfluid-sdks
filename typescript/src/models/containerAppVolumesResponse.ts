// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ContainerAppVolumeUsageDto,
  ContainerAppVolumeUsageDtoSerializer,
} from "./containerAppVolumeUsageDto.js";
/**
 * The persistent volumes of a container app, one entry per
 * `spec.persistence` entry in spec order — an app without persistence gets
 * an empty list, not an error.
 */
export interface ContainerAppVolumesResponse {
  resourceId: string;
  volumes: ContainerAppVolumeUsageDto[];
}

/** Converts `ContainerAppVolumesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppVolumesResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppVolumesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resource_id", "volumes"]),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      volumes: decodeList(
        json["volumes"],
        path,
        "volumes",
        (item: any, p: string, i: number) =>
          ContainerAppVolumeUsageDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ContainerAppVolumesResponse): any {
    return {
      ...extraProperties(value, ["resourceId", "volumes"]),
      resource_id: value.resourceId,
      volumes: value.volumes.map((item: any) =>
        ContainerAppVolumeUsageDtoSerializer.serialize(item)
      ),
    };
  },
};
