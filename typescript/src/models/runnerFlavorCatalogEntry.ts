// this file is @generated
import { extraProperties } from "../json.js";
import { type RunnerFlavorName, RunnerFlavorNameSerializer } from "./runnerFlavorName.js";
import {
  type RunnerResourcesDto,
  RunnerResourcesDtoSerializer,
} from "./runnerResourcesDto.js";
/** One rung of the catalog. */
export interface RunnerFlavorCatalogEntry {
  flavor: RunnerFlavorName;
  resources: RunnerResourcesDto;
}

/** Converts `RunnerFlavorCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorCatalogEntrySerializer = {
  parse(json: any): RunnerFlavorCatalogEntry {
    return {
      ...extraProperties(json, ["flavor", "resources"]),
      flavor: RunnerFlavorNameSerializer.parse(json["flavor"]),
      resources: RunnerResourcesDtoSerializer.parse(json["resources"]),
    };
  },

  serialize(value: RunnerFlavorCatalogEntry): any {
    return {
      ...extraProperties(value, ["flavor", "resources"]),
      flavor: RunnerFlavorNameSerializer.serialize(value.flavor),
      resources: RunnerResourcesDtoSerializer.serialize(value.resources),
    };
  },
};
