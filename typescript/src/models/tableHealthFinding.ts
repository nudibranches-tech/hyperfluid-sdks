// this file is @generated
import { extraProperties } from "../json.js";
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
  kind: TableHealthFindingKind;
  /** The measured value. Its unit depends on `kind`; see the variant docs. */
  observed: number;
  /**
   * The maintenance operation that fixes it — `compact_files`,
   * `expire_snapshots`.
   */
  remedy: string;
  severity: TableHealthSeverity;
  /**
   * The value `observed` had to cross for this finding to fire, on the same
   * scale. Returned so the UI can say what the verdict was measured against
   * instead of asking the reader to trust it.
   */
  threshold: number;
}

/** Converts `TableHealthFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableHealthFindingSerializer = {
  parse(json: any): TableHealthFinding {
    return {
      ...extraProperties(json, ["kind", "observed", "remedy", "severity", "threshold"]),
      kind: TableHealthFindingKindSerializer.parse(json["kind"]),
      observed: json["observed"],
      remedy: json["remedy"],
      severity: TableHealthSeveritySerializer.parse(json["severity"]),
      threshold: json["threshold"],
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
