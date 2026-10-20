// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A summary of a data container */
export interface DataContainerOverview {
  dataDockId: string;
  id: string;
  kind: string;
  name: string;
}

/** Converts `DataContainerOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataContainerOverviewSerializer = {
  parse(json: any, path = "$"): DataContainerOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "id", "kind", "name"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: DataContainerOverview): any {
    return {
      ...extraProperties(value, ["dataDockId", "id", "kind", "name"]),
      data_dock_id: value.dataDockId,
      id: value.id,
      kind: value.kind,
      name: value.name,
    };
  },
};
