// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
import { type Unit, UnitSerializer } from "./unit.js";
/**
 * One catalog panel offered as "alert on this panel" — everything the UI
 * needs without also shipping the PromQL template it renders from.
 */
export interface AlertablePanelDto {
  panelId: string;
  resourceKind: ResourceKind | (string & {});
  title: string;
  unit: Unit | (string & {});
}

/** Converts `AlertablePanelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertablePanelDtoSerializer = {
  parse(json: any, path = "$"): AlertablePanelDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["panel_id", "resource_kind", "title", "unit"]),
      panelId: decodeString(json["panel_id"], path, "panel_id"),
      resourceKind: ResourceKindSerializer.parse(
        json["resource_kind"],
        decodePath(path, "resource_kind")
      ),
      title: decodeString(json["title"], path, "title"),
      unit: UnitSerializer.parse(json["unit"], decodePath(path, "unit")),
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
