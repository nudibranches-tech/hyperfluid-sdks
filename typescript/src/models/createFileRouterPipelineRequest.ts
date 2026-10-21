// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeMap, decodeObject, decodePath } from "../decode.js";
import {
  type DestinationConfig,
  DestinationConfigSerializer,
} from "./destinationConfig.js";
import {
  type FileSorterSourceConfig,
  FileSorterSourceConfigSerializer,
} from "./fileSorterSourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** FileRouter pipeline request */
export interface CreateFileRouterPipelineRequest {
  defaultRoute?: DestinationConfig | null | undefined;
  pipeline: PipelineMetadata;
  /** Routing rules: label -> list of destinations */
  routingRules: { [key: string]: DestinationConfig[] };
  source: FileSorterSourceConfig;
}

/** Converts `CreateFileRouterPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFileRouterPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateFileRouterPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default_route", "pipeline", "routing_rules", "source"]),
      defaultRoute:
        json["default_route"] != null
          ? DestinationConfigSerializer.parse(
              json["default_route"],
              decodePath(path, "default_route")
            )
          : json["default_route"],
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      routingRules: decodeMap(
        json["routing_rules"],
        path,
        "routing_rules",
        (entry: any, p: string, key: string) =>
          decodeList(entry, p, key, (item: any, p: string, i: number) =>
            DestinationConfigSerializer.parse(item, decodePath(p, i))
          )
      ),
      source: FileSorterSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateFileRouterPipelineRequest): any {
    return {
      ...extraProperties(value, ["defaultRoute", "pipeline", "routingRules", "source"]),
      default_route:
        value.defaultRoute != null
          ? DestinationConfigSerializer.serialize(value.defaultRoute)
          : value.defaultRoute,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      routing_rules: Object.fromEntries(
        Object.entries(value.routingRules).map(([key, entry]) => [
          key,
          entry.map((item: any) => DestinationConfigSerializer.serialize(item)),
        ])
      ),
      source: FileSorterSourceConfigSerializer.serialize(value.source),
    };
  },
};
