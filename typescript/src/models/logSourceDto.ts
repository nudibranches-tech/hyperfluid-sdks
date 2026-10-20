// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): LogSourceDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["container", "hits", "pod"]),
      container:
        json["container"] != null
          ? decodeString(json["container"], path, "container")
          : json["container"],
      hits: decodeInteger(json["hits"], path, "hits"),
      pod: json["pod"] != null ? decodeString(json["pod"], path, "pod") : json["pod"],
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
