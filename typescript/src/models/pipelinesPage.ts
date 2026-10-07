// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): PipelinesPage {
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: json["data"].map((item: any) => PipelineResponseDataSerializer.parse(item)),
      limit: json["limit"],
      page: json["page"],
      total: json["total"],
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
