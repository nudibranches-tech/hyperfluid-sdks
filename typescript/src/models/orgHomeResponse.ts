// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type AttentionItem, AttentionItemSerializer } from "./attentionItem.js";
import { type Environment, EnvironmentSerializer } from "./environment.js";
import { type KindCount, KindCountSerializer } from "./kindCount.js";
import { type RecentItem, RecentItemSerializer } from "./recentItem.js";
/** What the org home shows, for the calling member only. */
export interface OrgHomeResponse {
  /** Failing, or in progress for over 30 minutes: counted from creation while a resource created in the last 24 hours is still being created, otherwise from the phase start where the kind records one; failing first, then the most recent phase, at most 20. */
  attention: AttentionItem[];
  /** Every resource that is failing or in progress too long, not capped at the 20 listed. */
  attentionTotal: number;
  counts: KindCount[];
  /** Resources created in the last 7 days. */
  createdThisWeek: number;
  /** The environments the caller may read. */
  environments: Environment[];
  /** Whether the organization has any environment at all, readable or not. */
  organizationHasEnvironments: boolean;
  /** Created in the last 7 days, newest first, at most 10. */
  recent: RecentItem[];
}

/** Converts `OrgHomeResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgHomeResponseSerializer = {
  parse(json: any, path = "$"): OrgHomeResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attention",
        "attention_total",
        "counts",
        "created_this_week",
        "environments",
        "organization_has_environments",
        "recent",
      ]),
      attention: decodeList(
        json["attention"],
        path,
        "attention",
        (item: any, p: string, i: number) =>
          AttentionItemSerializer.parse(item, decodePath(p, i))
      ),
      attentionTotal: decodeInteger(json["attention_total"], path, "attention_total"),
      counts: decodeList(
        json["counts"],
        path,
        "counts",
        (item: any, p: string, i: number) =>
          KindCountSerializer.parse(item, decodePath(p, i))
      ),
      createdThisWeek: decodeInteger(
        json["created_this_week"],
        path,
        "created_this_week"
      ),
      environments: decodeList(
        json["environments"],
        path,
        "environments",
        (item: any, p: string, i: number) =>
          EnvironmentSerializer.parse(item, decodePath(p, i))
      ),
      organizationHasEnvironments: decodeBoolean(
        json["organization_has_environments"],
        path,
        "organization_has_environments"
      ),
      recent: decodeList(
        json["recent"],
        path,
        "recent",
        (item: any, p: string, i: number) =>
          RecentItemSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: OrgHomeResponse): any {
    return {
      ...extraProperties(value, [
        "attention",
        "attentionTotal",
        "counts",
        "createdThisWeek",
        "environments",
        "organizationHasEnvironments",
        "recent",
      ]),
      attention: value.attention.map((item: any) =>
        AttentionItemSerializer.serialize(item)
      ),
      attention_total: value.attentionTotal,
      counts: value.counts.map((item: any) => KindCountSerializer.serialize(item)),
      created_this_week: value.createdThisWeek,
      environments: value.environments.map((item: any) =>
        EnvironmentSerializer.serialize(item)
      ),
      organization_has_environments: value.organizationHasEnvironments,
      recent: value.recent.map((item: any) => RecentItemSerializer.serialize(item)),
    };
  },
};
