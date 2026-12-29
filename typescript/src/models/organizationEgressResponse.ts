// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EgressLevelReportDto,
  EgressLevelReportDtoSerializer,
} from "./egressLevelReportDto.js";
import { type EgressOfferDto, EgressOfferDtoSerializer } from "./egressOfferDto.js";
import { type EgressOpeningDto, EgressOpeningDtoSerializer } from "./egressOpeningDto.js";
import {
  type EgressRequiredRuleDto,
  EgressRequiredRuleDtoSerializer,
} from "./egressRequiredRuleDto.js";
import { type LevelItemDto, LevelItemDtoSerializer } from "./levelItemDto.js";

export interface OrganizationEgressResponse {
  /** Applied rules an environment with its own list dropped: `"<environment slug>: <destination>"`. */
  droppedApplied: string[];
  followsPlatform: boolean;
  items: LevelItemDto[];
  /** The list it names does not exist: the organization holds nothing. */
  listMissing: boolean;
  /** The organization's own list, when it keeps one. */
  listName?: string | null | undefined;
  /** Empty when following the platform. */
  offers: EgressOfferDto[];
  /** What the platform opened for this organization alone. */
  openings: EgressOpeningDto[];
  report: EgressLevelReportDto;
  /** What every workload of the organization reaches, whatever the lists. */
  required: EgressRequiredRuleDto[];
  /**
   * The version of the organization's own list as read, when it keeps
   * one. Give it back as `resource_version` on the level write: a list
   * that changed since (an entry a reviewer accepted) is not overwritten
   * (409 `concurrent_write`).
   */
  resourceVersion?: string | null | undefined;
}

/** Converts `OrganizationEgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationEgressResponseSerializer = {
  parse(json: any, path = "$"): OrganizationEgressResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "dropped_applied",
        "follows_platform",
        "items",
        "list_missing",
        "list_name",
        "offers",
        "openings",
        "report",
        "required",
        "resource_version",
      ]),
      droppedApplied: decodeList(
        json["dropped_applied"],
        path,
        "dropped_applied",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      followsPlatform: decodeBoolean(json["follows_platform"], path, "follows_platform"),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        LevelItemDtoSerializer.parse(item, decodePath(p, i))
      ),
      listMissing: decodeBoolean(json["list_missing"], path, "list_missing"),
      listName:
        json["list_name"] != null
          ? decodeString(json["list_name"], path, "list_name")
          : json["list_name"],
      offers: decodeList(
        json["offers"],
        path,
        "offers",
        (item: any, p: string, i: number) =>
          EgressOfferDtoSerializer.parse(item, decodePath(p, i))
      ),
      openings: decodeList(
        json["openings"],
        path,
        "openings",
        (item: any, p: string, i: number) =>
          EgressOpeningDtoSerializer.parse(item, decodePath(p, i))
      ),
      report: EgressLevelReportDtoSerializer.parse(
        json["report"],
        decodePath(path, "report")
      ),
      required: decodeList(
        json["required"],
        path,
        "required",
        (item: any, p: string, i: number) =>
          EgressRequiredRuleDtoSerializer.parse(item, decodePath(p, i))
      ),
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
    };
  },

  serialize(value: OrganizationEgressResponse): any {
    return {
      ...extraProperties(value, [
        "droppedApplied",
        "followsPlatform",
        "items",
        "listMissing",
        "listName",
        "offers",
        "openings",
        "report",
        "required",
        "resourceVersion",
      ]),
      dropped_applied: value.droppedApplied,
      follows_platform: value.followsPlatform,
      items: value.items.map((item: any) => LevelItemDtoSerializer.serialize(item)),
      list_missing: value.listMissing,
      list_name: value.listName,
      offers: value.offers.map((item: any) => EgressOfferDtoSerializer.serialize(item)),
      openings: value.openings.map((item: any) =>
        EgressOpeningDtoSerializer.serialize(item)
      ),
      report: EgressLevelReportDtoSerializer.serialize(value.report),
      required: value.required.map((item: any) =>
        EgressRequiredRuleDtoSerializer.serialize(item)
      ),
      resource_version: value.resourceVersion,
    };
  },
};
