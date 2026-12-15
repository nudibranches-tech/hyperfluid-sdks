// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type PortfolioApp, PortfolioAppSerializer } from "./portfolioApp.js";
import { type PortfolioCounts, PortfolioCountsSerializer } from "./portfolioCounts.js";
/** What `GET portfolio` returns. */
export interface Portfolio {
  /** Every app, by name. */
  apps: PortfolioApp[];
  counts: PortfolioCounts;
}

/** Converts `Portfolio` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortfolioSerializer = {
  parse(json: any, path = "$"): Portfolio {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["apps", "counts"]),
      apps: decodeList(json["apps"], path, "apps", (item: any, p: string, i: number) =>
        PortfolioAppSerializer.parse(item, decodePath(p, i))
      ),
      counts: PortfolioCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
    };
  },

  serialize(value: Portfolio): any {
    return {
      ...extraProperties(value, ["apps", "counts"]),
      apps: value.apps.map((item: any) => PortfolioAppSerializer.serialize(item)),
      counts: PortfolioCountsSerializer.serialize(value.counts),
    };
  },
};
