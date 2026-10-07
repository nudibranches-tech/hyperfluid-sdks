// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CreateFileRouterPipelineRequest {
    return {
      ...extraProperties(json, ["default_route", "pipeline", "routing_rules", "source"]),
      defaultRoute:
        json["default_route"] != null
          ? DestinationConfigSerializer.parse(json["default_route"])
          : json["default_route"],
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      routingRules: Object.fromEntries(
        Object.entries(json["routing_rules"]).map(([key, entry]: [string, any]) => [
          key,
          entry.map((item: any) => DestinationConfigSerializer.parse(item)),
        ])
      ),
      source: FileSorterSourceConfigSerializer.parse(json["source"]),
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
