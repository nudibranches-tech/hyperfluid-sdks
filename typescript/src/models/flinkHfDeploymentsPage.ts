// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FlinkHfDeploymentResponse,
  FlinkHfDeploymentResponseSerializer,
} from "./flinkHfDeploymentResponse.js";
/** One page of deployments and the total matching the same filters. */
export interface FlinkHfDeploymentsPage {
  data: FlinkHfDeploymentResponse[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `FlinkHfDeploymentsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkHfDeploymentsPageSerializer = {
  parse(json: any, path = "$"): FlinkHfDeploymentsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        FlinkHfDeploymentResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: FlinkHfDeploymentsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        FlinkHfDeploymentResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
