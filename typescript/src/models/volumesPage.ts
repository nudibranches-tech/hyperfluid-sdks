// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type VolumeResponse, VolumeResponseSerializer } from "./volumeResponse.js";
/**
 * One page of volumes, plus the total matching the same filters so the
 * console can render a page count.
 */
export interface VolumesPage {
  data: VolumeResponse[];
  limit: number;
  page: number;
  /** Rows matching the filters across every page. */
  total: number;
}

/** Converts `VolumesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumesPageSerializer = {
  parse(json: any, path = "$"): VolumesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        VolumeResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: VolumesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) => VolumeResponseSerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
