// this file is @generated
import { extraProperties } from "../json.js";
/** A summary of a data container */
export interface DataContainerOverview {
  dataDockId: string;
  id: string;
  kind: string;
  name: string;
}

/** Converts `DataContainerOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataContainerOverviewSerializer = {
  parse(json: any): DataContainerOverview {
    return {
      ...extraProperties(json, ["data_dock_id", "id", "kind", "name"]),
      dataDockId: json["data_dock_id"],
      id: json["id"],
      kind: json["kind"],
      name: json["name"],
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
