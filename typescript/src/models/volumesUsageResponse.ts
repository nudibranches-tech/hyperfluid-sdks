// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type VolumeFillDto, VolumeFillDtoSerializer } from "./volumeFillDto.js";
/** Current fill of every volume of an environment. */
export interface VolumesUsageResponse {
  harborId: string;
  /**
   * One entry per volume the kubelet reported in the last minutes, by
   * name. A volume that is absent has no recent figure (not attached, or
   * its node serves no stats).
   */
  volumes: VolumeFillDto[];
}

/** Converts `VolumesUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumesUsageResponseSerializer = {
  parse(json: any, path = "$"): VolumesUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "volumes"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      volumes: decodeList(
        json["volumes"],
        path,
        "volumes",
        (item: any, p: string, i: number) =>
          VolumeFillDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VolumesUsageResponse): any {
    return {
      ...extraProperties(value, ["harborId", "volumes"]),
      harbor_id: value.harborId,
      volumes: value.volumes.map((item: any) => VolumeFillDtoSerializer.serialize(item)),
    };
  },
};
