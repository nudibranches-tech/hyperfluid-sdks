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
  type DeclaredExtension,
  DeclaredExtensionSerializer,
} from "./declaredExtension.js";
import { type ExtensionStatus, ExtensionStatusSerializer } from "./extensionStatus.js";
/** One catalog extension, as it applies to this instance. */
export interface ExtensionCatalogItem {
  /**
   * Whether this instance's engine offers it. `false` explains itself
   * through `requires_engine`.
   */
  available: boolean;
  /**
   * `geospatial`, `federation`, `ai`, `search`, `indexing`, `types`,
   * `utilities`, `observability` or `security`.
   */
  category: string;
  declared?: DeclaredExtension | null | undefined;
  dependsOn: string[];
  description: string;
  name: string;
  /** The extension opens outbound connections to hosts the tenant picks. */
  networkEgress: boolean;
  /**
   * Engine (image flavour) the extension ships in, when it is not the
   * default one.
   */
  requiresEngine?: string | null | undefined;
  /** Enabling it restarts the instances. */
  requiresRestart: boolean;
  status?: ExtensionStatus | null | undefined;
}

/** Converts `ExtensionCatalogItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionCatalogItemSerializer = {
  parse(json: any, path = "$"): ExtensionCatalogItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "category",
        "declared",
        "depends_on",
        "description",
        "name",
        "network_egress",
        "requires_engine",
        "requires_restart",
        "status",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      category: decodeString(json["category"], path, "category"),
      declared:
        json["declared"] != null
          ? DeclaredExtensionSerializer.parse(
              json["declared"],
              decodePath(path, "declared")
            )
          : json["declared"],
      dependsOn: decodeList(
        json["depends_on"],
        path,
        "depends_on",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      description: decodeString(json["description"], path, "description"),
      name: decodeString(json["name"], path, "name"),
      networkEgress: decodeBoolean(json["network_egress"], path, "network_egress"),
      requiresEngine:
        json["requires_engine"] != null
          ? decodeString(json["requires_engine"], path, "requires_engine")
          : json["requires_engine"],
      requiresRestart: decodeBoolean(json["requires_restart"], path, "requires_restart"),
      status:
        json["status"] != null
          ? ExtensionStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
    };
  },

  serialize(value: ExtensionCatalogItem): any {
    return {
      ...extraProperties(value, [
        "available",
        "category",
        "declared",
        "dependsOn",
        "description",
        "name",
        "networkEgress",
        "requiresEngine",
        "requiresRestart",
        "status",
      ]),
      available: value.available,
      category: value.category,
      declared:
        value.declared != null
          ? DeclaredExtensionSerializer.serialize(value.declared)
          : value.declared,
      depends_on: value.dependsOn,
      description: value.description,
      name: value.name,
      network_egress: value.networkEgress,
      requires_engine: value.requiresEngine,
      requires_restart: value.requiresRestart,
      status:
        value.status != null
          ? ExtensionStatusSerializer.serialize(value.status)
          : value.status,
    };
  },
};
