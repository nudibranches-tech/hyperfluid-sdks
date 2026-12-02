// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ArgocdApplicationSummary,
  ArgocdApplicationSummarySerializer,
} from "./argocdApplicationSummary.js";
import {
  type ArgocdConnectionSummary,
  ArgocdConnectionSummarySerializer,
} from "./argocdConnectionSummary.js";
import { type ArgocdCounters, ArgocdCountersSerializer } from "./argocdCounters.js";

export interface ArgocdApplicationListResponse {
  connection: ArgocdConnectionSummary;
  counters: ArgocdCounters;
  items: ArgocdApplicationSummary[];
}

/** Converts `ArgocdApplicationListResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdApplicationListResponseSerializer = {
  parse(json: any, path = "$"): ArgocdApplicationListResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["connection", "counters", "items"]),
      connection: ArgocdConnectionSummarySerializer.parse(
        json["connection"],
        decodePath(path, "connection")
      ),
      counters: ArgocdCountersSerializer.parse(
        json["counters"],
        decodePath(path, "counters")
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ArgocdApplicationSummarySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ArgocdApplicationListResponse): any {
    return {
      ...extraProperties(value, ["connection", "counters", "items"]),
      connection: ArgocdConnectionSummarySerializer.serialize(value.connection),
      counters: ArgocdCountersSerializer.serialize(value.counters),
      items: value.items.map((item: any) =>
        ArgocdApplicationSummarySerializer.serialize(item)
      ),
    };
  },
};
