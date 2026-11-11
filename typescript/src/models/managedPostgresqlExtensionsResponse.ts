// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ExtensionCatalogItem,
  ExtensionCatalogItemSerializer,
} from "./extensionCatalogItem.js";
import { type ExtensionStatus, ExtensionStatusSerializer } from "./extensionStatus.js";

export interface ManagedPostgresqlExtensionsResponse {
  /** The instance's engine: `postgresql`, `postgis` or `timescaledb`. */
  engine: string;
  /**
   * The whole catalog, in a stable order, each entry joined with this
   * instance's declaration and observed state.
   */
  extensions: ExtensionCatalogItem[];
  /**
   * Observed entries that are not in the catalog (a manifest applied to the
   * cluster named something the platform does not offer). Always `failed`.
   */
  uncatalogued: ExtensionStatus[];
}

/** Converts `ManagedPostgresqlExtensionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlExtensionsResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlExtensionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["engine", "extensions", "uncatalogued"]),
      engine: decodeString(json["engine"], path, "engine"),
      extensions: decodeList(
        json["extensions"],
        path,
        "extensions",
        (item: any, p: string, i: number) =>
          ExtensionCatalogItemSerializer.parse(item, decodePath(p, i))
      ),
      uncatalogued: decodeList(
        json["uncatalogued"],
        path,
        "uncatalogued",
        (item: any, p: string, i: number) =>
          ExtensionStatusSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ManagedPostgresqlExtensionsResponse): any {
    return {
      ...extraProperties(value, ["engine", "extensions", "uncatalogued"]),
      engine: value.engine,
      extensions: value.extensions.map((item: any) =>
        ExtensionCatalogItemSerializer.serialize(item)
      ),
      uncatalogued: value.uncatalogued.map((item: any) =>
        ExtensionStatusSerializer.serialize(item)
      ),
    };
  },
};
