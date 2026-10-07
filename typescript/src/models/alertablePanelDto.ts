// this file is @generated
import { extraProperties } from "../json.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
import { type Unit, UnitSerializer } from "./unit.js";
/**
 * One catalog panel offered as "alert on this panel" — everything the UI
 * needs without also shipping the PromQL template it renders from.
 */
export interface AlertablePanelDto {
  panelId: string;
  resourceKind: ResourceKind;
  title: string;
  unit: Unit;
}

/** Converts `AlertablePanelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertablePanelDtoSerializer = {
  parse(json: any): AlertablePanelDto {
    return {
      ...extraProperties(json, ["panel_id", "resource_kind", "title", "unit"]),
      panelId: json["panel_id"],
      resourceKind: ResourceKindSerializer.parse(json["resource_kind"]),
      title: json["title"],
      unit: UnitSerializer.parse(json["unit"]),
    };
  },

  serialize(value: AlertablePanelDto): any {
    return {
      ...extraProperties(value, ["panelId", "resourceKind", "title", "unit"]),
      panel_id: value.panelId,
      resource_kind: ResourceKindSerializer.serialize(value.resourceKind),
      title: value.title,
      unit: UnitSerializer.serialize(value.unit),
    };
  },
};
