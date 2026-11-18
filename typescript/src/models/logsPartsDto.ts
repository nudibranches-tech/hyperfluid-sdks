// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type PartStatus, PartStatusSerializer } from "./partStatus.js";
/**
 * Which parts of a logs answer were computed (ADR-0064 §4.1). A part that is
 * `skipped`, `failed`, `timeout` or `busy` is empty on purpose: the status is
 * what tells "nothing matched" from "not answered".
 */
export interface LogsPartsDto {
  entries: PartStatus | (string & {});
  histogram: PartStatus | (string & {});
  sources: PartStatus | (string & {});
}

/** Converts `LogsPartsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogsPartsDtoSerializer = {
  parse(json: any, path = "$"): LogsPartsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "histogram", "sources"]),
      entries: PartStatusSerializer.parse(json["entries"], decodePath(path, "entries")),
      histogram: PartStatusSerializer.parse(
        json["histogram"],
        decodePath(path, "histogram")
      ),
      sources: PartStatusSerializer.parse(json["sources"], decodePath(path, "sources")),
    };
  },

  serialize(value: LogsPartsDto): any {
    return {
      ...extraProperties(value, ["entries", "histogram", "sources"]),
      entries: PartStatusSerializer.serialize(value.entries),
      histogram: PartStatusSerializer.serialize(value.histogram),
      sources: PartStatusSerializer.serialize(value.sources),
    };
  },
};
