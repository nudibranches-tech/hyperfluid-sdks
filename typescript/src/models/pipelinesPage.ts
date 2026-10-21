// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PipelineResponseData,
  PipelineResponseDataSerializer,
} from "./pipelineResponseData.js";
/**
 * One page of `GET /organizations/{organization_id}/pipelines`.
 *
 * Shape mirrors `ManagedPostgresqlBackupsPage` (`data`/`total`/`page`/`limit`) —
 * same pagination contract, different resource.
 */
export interface PipelinesPage {
  data: PipelineResponseData[];
  /** Page size actually served. */
  limit: number;
  /** Zero-based page index actually served. */
  page: number;
  /**
   * Total rows matching the filters, ignoring `page`/`limit` — for the
   * caller to compute page count.
   */
  total: number;
}

/** Converts `PipelinesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelinesPageSerializer = {
  parse(json: any, path = "$"): PipelinesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        PipelineResponseDataSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: PipelinesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) => PipelineResponseDataSerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
