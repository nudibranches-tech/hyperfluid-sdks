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
import { type EgressListDto, EgressListDtoSerializer } from "./egressListDto.js";
import {
  type HarborEgressEntryDto,
  HarborEgressEntryDtoSerializer,
} from "./harborEgressEntryDto.js";
import { type LevelItemDto, LevelItemDtoSerializer } from "./levelItemDto.js";

export interface HarborEgressResponse {
  followsOrganization: boolean;
  items: LevelItemDto[];
  /** The list it names does not exist: the environment holds nothing. */
  listMissing: boolean;
  /** The environment's own list, when it keeps one. */
  listName?: string | null | undefined;
  /** The attachable lists (never the environment's own list). */
  lists: EgressListDto[];
  /** Entries of the environment's own list the organization does not hold. */
  notCovered: HarborEgressEntryDto[];
  report: EgressLevelReportDto;
  /**
   * The version of the environment's own list as read, when it keeps
   * one. Give it back as `resource_version` on the level write (409
   * `concurrent_write` when the list changed since).
   */
  resourceVersion?: string | null | undefined;
}

/** Converts `HarborEgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborEgressResponseSerializer = {
  parse(json: any, path = "$"): HarborEgressResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "follows_organization",
        "items",
        "list_missing",
        "list_name",
        "lists",
        "not_covered",
        "report",
        "resource_version",
      ]),
      followsOrganization: decodeBoolean(
        json["follows_organization"],
        path,
        "follows_organization"
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        LevelItemDtoSerializer.parse(item, decodePath(p, i))
      ),
      listMissing: decodeBoolean(json["list_missing"], path, "list_missing"),
      listName:
        json["list_name"] != null
          ? decodeString(json["list_name"], path, "list_name")
          : json["list_name"],
      lists: decodeList(json["lists"], path, "lists", (item: any, p: string, i: number) =>
        EgressListDtoSerializer.parse(item, decodePath(p, i))
      ),
      notCovered: decodeList(
        json["not_covered"],
        path,
        "not_covered",
        (item: any, p: string, i: number) =>
          HarborEgressEntryDtoSerializer.parse(item, decodePath(p, i))
      ),
      report: EgressLevelReportDtoSerializer.parse(
        json["report"],
        decodePath(path, "report")
      ),
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
    };
  },

  serialize(value: HarborEgressResponse): any {
    return {
      ...extraProperties(value, [
        "followsOrganization",
        "items",
        "listMissing",
        "listName",
        "lists",
        "notCovered",
        "report",
        "resourceVersion",
      ]),
      follows_organization: value.followsOrganization,
      items: value.items.map((item: any) => LevelItemDtoSerializer.serialize(item)),
      list_missing: value.listMissing,
      list_name: value.listName,
      lists: value.lists.map((item: any) => EgressListDtoSerializer.serialize(item)),
      not_covered: value.notCovered.map((item: any) =>
        HarborEgressEntryDtoSerializer.serialize(item)
      ),
      report: EgressLevelReportDtoSerializer.serialize(value.report),
      resource_version: value.resourceVersion,
    };
  },
};
