// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type RedTeamExportedRun,
  RedTeamExportedRunSerializer,
} from "./redTeamExportedRun.js";
import {
  type RedTeamFindingResponse,
  RedTeamFindingResponseSerializer,
} from "./redTeamFindingResponse.js";
/**
 * `GET …/export/findings`: every stored record of the run, the three
 * verdicts included, with the identity each tracked one is linked to.
 */
export interface RedTeamFindingsExport {
  findings: RedTeamFindingResponse[];
  /** Always `hyperfluid.red_team.findings`. */
  format: string;
  /** The method (ADR-0066 Licence): the skill, its licence and commit. */
  method: string;
  run: RedTeamExportedRun;
  /** The version of this format: 1. */
  version: number;
}

/** Converts `RedTeamFindingsExport` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingsExportSerializer = {
  parse(json: any, path = "$"): RedTeamFindingsExport {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["findings", "format", "method", "run", "version"]),
      findings: decodeList(
        json["findings"],
        path,
        "findings",
        (item: any, p: string, i: number) =>
          RedTeamFindingResponseSerializer.parse(item, decodePath(p, i))
      ),
      format: decodeString(json["format"], path, "format"),
      method: decodeString(json["method"], path, "method"),
      run: RedTeamExportedRunSerializer.parse(json["run"], decodePath(path, "run")),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: RedTeamFindingsExport): any {
    return {
      ...extraProperties(value, ["findings", "format", "method", "run", "version"]),
      findings: value.findings.map((item: any) =>
        RedTeamFindingResponseSerializer.serialize(item)
      ),
      format: value.format,
      method: value.method,
      run: RedTeamExportedRunSerializer.serialize(value.run),
      version: value.version,
    };
  },
};
