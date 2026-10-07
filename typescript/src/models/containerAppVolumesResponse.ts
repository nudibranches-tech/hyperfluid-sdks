// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ContainerAppVolumesResponse {
    return {
      ...extraProperties(json, ["resource_id", "volumes"]),
      resourceId: json["resource_id"],
      volumes: json["volumes"].map((item: any) =>
        ContainerAppVolumeUsageDtoSerializer.parse(item)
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
