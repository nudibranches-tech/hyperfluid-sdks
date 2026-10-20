// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ContainerAppUsageDto,
  ContainerAppUsageDtoSerializer,
} from "./containerAppUsageDto.js";
/** Usage of every container app of an environment over a range. */
export interface ContainerAppsUsageResponse {
  /**
   * One entry per app of the environment, in the order of the app list.
   * An app with no sample in the range (stopped, never started, or
   * metrics not collected yet) is present with empty series.
   */
  apps: ContainerAppUsageDto[];
  harborId: string;
  /** Wire form of the range (`"24h"`, …). */
  range: string;
}

/** Converts `ContainerAppsUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppsUsageResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppsUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["apps", "harbor_id", "range"]),
      apps: decodeList(json["apps"], path, "apps", (item: any, p: string, i: number) =>
        ContainerAppUsageDtoSerializer.parse(item, decodePath(p, i))
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      range: decodeString(json["range"], path, "range"),
    };
  },

  serialize(value: ContainerAppsUsageResponse): any {
    return {
      ...extraProperties(value, ["apps", "harborId", "range"]),
      apps: value.apps.map((item: any) => ContainerAppUsageDtoSerializer.serialize(item)),
      harbor_id: value.harborId,
      range: value.range,
    };
  },
};
