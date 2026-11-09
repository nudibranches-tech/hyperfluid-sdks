// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type IcebergOptimizeRun,
  IcebergOptimizeRunSerializer,
} from "./icebergOptimizeRun.js";
/**
 * One page of `GET /data-containers/{data_container_id}/optimize/history`.
 *
 * Same pagination contract as `PipelinesPage` (`data`/`total`/`page`/`limit`).
 */
export interface IcebergOptimizeRunsPage {
  /**
   * Newest first. Each run comes without its heavy fields (`error_details`,
   * `log_output` and `table_results` are `null`); the run's own route
   * returns them.
   */
  data: IcebergOptimizeRun[];
  /** Page size actually served. */
  limit: number;
  /** Zero-based page index actually served. */
  page: number;
  /** Every run of this catalog, ignoring `page`/`limit`. */
  total: number;
}

/** Converts `IcebergOptimizeRunsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergOptimizeRunsPageSerializer = {
  parse(json: any, path = "$"): IcebergOptimizeRunsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        IcebergOptimizeRunSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: IcebergOptimizeRunsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) => IcebergOptimizeRunSerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
