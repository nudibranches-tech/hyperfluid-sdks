// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Grouping dimension for `GET .../bifrost/top` (ADR-0022).
 *
 * `Tier` is NOT a LogsQL grouping field — Bifrost events carry no
 * `sensitivity_tier` (classification lives in Console/Vauban, not Bifrost).
 * The inbound handler serves it by running the `Table` grouping and joining
 * each table's tier from `table_classifications_service` at read time (see
 * `handlers::monitoring::bifrost::get_bifrost_top`), which is why the
 * domain-level [`super::ports::BifrostConsumptionService::top`] method takes
 * the narrower [`TopGroupBy`] instead of this wire enum.
 */
export const TopDimension = {
  Table: "table",
  Principal: "principal",
  Protocol: "protocol",
  Tier: "tier",
} as const;
export type TopDimension = (typeof TopDimension)[keyof typeof TopDimension];

/** Converts `TopDimension` values from (`parse`) and to (`serialize`) their JSON form. */
export const TopDimensionSerializer = {
  parse(json: any, path = "$"): TopDimension {
    return decodeString(json, path) as TopDimension;
  },

  serialize(value: TopDimension | (string & {})): any {
    return value;
  },
};
