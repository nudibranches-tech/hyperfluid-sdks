// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A (pod, container) log source in scope, with a hit count — powers the logs
 * explorer's source dropdown (ADR-0020). Independent of the active
 * search/level/source filters so the dropdown stays stable.
 */
export interface LogSourceDto {
  container?: string | null | undefined;
  hits: number;
  pod?: string | null | undefined;
}

/** Converts `LogSourceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogSourceDtoSerializer = {
  parse(json: any): LogSourceDto {
    return {
      ...extraProperties(json, ["container", "hits", "pod"]),
      container: json["container"],
      hits: json["hits"],
      pod: json["pod"],
    };
  },

  serialize(value: LogSourceDto): any {
    return {
      ...extraProperties(value, ["container", "hits", "pod"]),
      container: value.container,
      hits: value.hits,
      pod: value.pod,
    };
  },
};
