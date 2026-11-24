// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CoverageStatus, CoverageStatusSerializer } from "./coverageStatus.js";
import { type CoverageUnit, CoverageUnitSerializer } from "./coverageUnit.js";

export interface RedTeamCoverageUnitResponse {
  coverageId: string;
  status: CoverageStatus | (string & {});
  unit: CoverageUnit;
}

/** Converts `RedTeamCoverageUnitResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamCoverageUnitResponseSerializer = {
  parse(json: any, path = "$"): RedTeamCoverageUnitResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["coverage_id", "status", "unit"]),
      coverageId: decodeString(json["coverage_id"], path, "coverage_id"),
      status: CoverageStatusSerializer.parse(json["status"], decodePath(path, "status")),
      unit: CoverageUnitSerializer.parse(json["unit"], decodePath(path, "unit")),
    };
  },

  serialize(value: RedTeamCoverageUnitResponse): any {
    return {
      ...extraProperties(value, ["coverageId", "status", "unit"]),
      coverage_id: value.coverageId,
      status: CoverageStatusSerializer.serialize(value.status),
      unit: CoverageUnitSerializer.serialize(value.unit),
    };
  },
};
