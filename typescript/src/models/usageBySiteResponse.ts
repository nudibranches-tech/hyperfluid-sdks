// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodePath } from "../decode.js";
import { type SiteUsage, SiteUsageSerializer } from "./siteUsage.js";

export interface UsageBySiteResponse {
  from: Date;
  rows: SiteUsage[];
  to: Date;
}

/** Converts `UsageBySiteResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageBySiteResponseSerializer = {
  parse(json: any, path = "$"): UsageBySiteResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "rows", "to"]),
      from: decodeDateTime(json["from"], path, "from"),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        SiteUsageSerializer.parse(item, decodePath(p, i))
      ),
      to: decodeDateTime(json["to"], path, "to"),
    };
  },

  serialize(value: UsageBySiteResponse): any {
    return {
      ...extraProperties(value, ["from", "rows", "to"]),
      from: value.from,
      rows: value.rows.map((item: any) => SiteUsageSerializer.serialize(item)),
      to: value.to,
    };
  },
};
