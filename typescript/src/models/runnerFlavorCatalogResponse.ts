// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type CustomFlavorBoundsDto,
  CustomFlavorBoundsDtoSerializer,
} from "./customFlavorBoundsDto.js";
import {
  type RunnerFlavorCatalogEntry,
  RunnerFlavorCatalogEntrySerializer,
} from "./runnerFlavorCatalogEntry.js";
import { type RunnerFlavorName, RunnerFlavorNameSerializer } from "./runnerFlavorName.js";
/** The platform's runner sizing catalog. */
export interface RunnerFlavorCatalogResponse {
  customBounds: CustomFlavorBoundsDto;
  defaultFlavor: RunnerFlavorName | (string & {});
  flavors: RunnerFlavorCatalogEntry[];
}

/** Converts `RunnerFlavorCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorCatalogResponseSerializer = {
  parse(json: any, path = "$"): RunnerFlavorCatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["custom_bounds", "default_flavor", "flavors"]),
      customBounds: CustomFlavorBoundsDtoSerializer.parse(
        json["custom_bounds"],
        decodePath(path, "custom_bounds")
      ),
      defaultFlavor: RunnerFlavorNameSerializer.parse(
        json["default_flavor"],
        decodePath(path, "default_flavor")
      ),
      flavors: decodeList(
        json["flavors"],
        path,
        "flavors",
        (item: any, p: string, i: number) =>
          RunnerFlavorCatalogEntrySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RunnerFlavorCatalogResponse): any {
    return {
      ...extraProperties(value, ["customBounds", "defaultFlavor", "flavors"]),
      custom_bounds: CustomFlavorBoundsDtoSerializer.serialize(value.customBounds),
      default_flavor: RunnerFlavorNameSerializer.serialize(value.defaultFlavor),
      flavors: value.flavors.map((item: any) =>
        RunnerFlavorCatalogEntrySerializer.serialize(item)
      ),
    };
  },
};
