// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TableHealthFindingKind,
  TableHealthFindingKindSerializer,
} from "./tableHealthFindingKind.js";
import {
  type TableHealthSeverity,
  TableHealthSeveritySerializer,
} from "./tableHealthSeverity.js";
/** One reason a table is not healthy. */
export interface TableHealthFinding {
  kind: TableHealthFindingKind | (string & {});
  /** The measured value. Its unit depends on `kind`; see the variant docs. */
  observed: number;
  /**
   * The maintenance operation that fixes it — `compact_files`,
   * `expire_snapshots`.
   */
  remedy: string;
  severity: TableHealthSeverity | (string & {});
  /**
   * The value `observed` had to cross for this finding to fire, on the same
   * scale. Returned so the UI can say what the verdict was measured against
   * instead of asking the reader to trust it.
   */
  threshold: number;
}

/** Converts `TableHealthFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableHealthFindingSerializer = {
  parse(json: any, path = "$"): TableHealthFinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "observed", "remedy", "severity", "threshold"]),
      kind: TableHealthFindingKindSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      observed: decodeNumber(json["observed"], path, "observed"),
      remedy: decodeString(json["remedy"], path, "remedy"),
      severity: TableHealthSeveritySerializer.parse(
        json["severity"],
        decodePath(path, "severity")
      ),
      threshold: decodeNumber(json["threshold"], path, "threshold"),
    };
  },

  serialize(value: TableHealthFinding): any {
    return {
      ...extraProperties(value, ["kind", "observed", "remedy", "severity", "threshold"]),
      kind: TableHealthFindingKindSerializer.serialize(value.kind),
      observed: value.observed,
      remedy: value.remedy,
      severity: TableHealthSeveritySerializer.serialize(value.severity),
      threshold: value.threshold,
    };
  },
};
