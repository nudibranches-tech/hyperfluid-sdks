// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type RunnerFlavorName, RunnerFlavorNameSerializer } from "./runnerFlavorName.js";
import {
  type RunnerResourcesDto,
  RunnerResourcesDtoSerializer,
} from "./runnerResourcesDto.js";
/** One rung of the catalog. */
export interface RunnerFlavorCatalogEntry {
  flavor: RunnerFlavorName | (string & {});
  resources: RunnerResourcesDto;
}

/** Converts `RunnerFlavorCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorCatalogEntrySerializer = {
  parse(json: any, path = "$"): RunnerFlavorCatalogEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["flavor", "resources"]),
      flavor: RunnerFlavorNameSerializer.parse(
        json["flavor"],
        decodePath(path, "flavor")
      ),
      resources: RunnerResourcesDtoSerializer.parse(
        json["resources"],
        decodePath(path, "resources")
      ),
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
