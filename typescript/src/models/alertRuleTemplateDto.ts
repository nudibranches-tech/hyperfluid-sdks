// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Comparator, ComparatorSerializer } from "./comparator.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";

export interface AlertRuleTemplateDto {
  comparator: Comparator | (string & {});
  defaultCritical?: number | null | undefined;
  defaultForSeconds: number;
  defaultWarning?: number | null | undefined;
  description: string;
  id: string;
  /** The catalog panel the rule watches (`GET .../alerting/alertable-panels`). */
  panelId: string;
  resourceKind: ResourceKind | (string & {});
  title: string;
}

/** Converts `AlertRuleTemplateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertRuleTemplateDtoSerializer = {
  parse(json: any, path = "$"): AlertRuleTemplateDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "comparator",
        "default_critical",
        "default_for_seconds",
        "default_warning",
        "description",
        "id",
        "panel_id",
        "resource_kind",
        "title",
      ]),
      comparator: ComparatorSerializer.parse(
        json["comparator"],
        decodePath(path, "comparator")
      ),
      defaultCritical:
        json["default_critical"] != null
          ? decodeNumber(json["default_critical"], path, "default_critical")
          : json["default_critical"],
      defaultForSeconds: decodeInteger(
        json["default_for_seconds"],
        path,
        "default_for_seconds"
      ),
      defaultWarning:
        json["default_warning"] != null
          ? decodeNumber(json["default_warning"], path, "default_warning")
          : json["default_warning"],
      description: decodeString(json["description"], path, "description"),
      id: decodeString(json["id"], path, "id"),
      panelId: decodeString(json["panel_id"], path, "panel_id"),
      resourceKind: ResourceKindSerializer.parse(
        json["resource_kind"],
        decodePath(path, "resource_kind")
      ),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: AlertRuleTemplateDto): any {
    return {
      ...extraProperties(value, [
        "comparator",
        "defaultCritical",
        "defaultForSeconds",
        "defaultWarning",
        "description",
        "id",
        "panelId",
        "resourceKind",
        "title",
      ]),
      comparator: ComparatorSerializer.serialize(value.comparator),
      default_critical: value.defaultCritical,
      default_for_seconds: value.defaultForSeconds,
      default_warning: value.defaultWarning,
      description: value.description,
      id: value.id,
      panel_id: value.panelId,
      resource_kind: ResourceKindSerializer.serialize(value.resourceKind),
      title: value.title,
    };
  },
};
