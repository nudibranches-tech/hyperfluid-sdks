// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionEngine,
  HelmConversionEngineSerializer,
} from "./helmConversionEngine.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** `POST /runs`. `model` is not on it: the environment's settings choose it. */
export interface StartHelmConversionRunRequest {
  /** The chart's directory, repository-relative; `.` is the root. */
  chartPath: string;
  egress?: WorkloadEgress | null | undefined;
  engine: HelmConversionEngine;
  /**
   * What is converted, never what is pushed. Absent: the repository's
   * default ref.
   */
  ref?: string | null | undefined;
  repositoryId: string;
  /** A values file, relative to the repository root. */
  valuesFile?: string | null | undefined;
}

/** Converts `StartHelmConversionRunRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const StartHelmConversionRunRequestSerializer = {
  parse(json: any, path = "$"): StartHelmConversionRunRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "chart_path",
        "egress",
        "engine",
        "ref",
        "repository_id",
        "values_file",
      ]),
      chartPath: decodeString(json["chart_path"], path, "chart_path"),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      engine: HelmConversionEngineSerializer.parse(
        json["engine"],
        decodePath(path, "engine")
      ),
      ref: json["ref"] != null ? decodeString(json["ref"], path, "ref") : json["ref"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      valuesFile:
        json["values_file"] != null
          ? decodeString(json["values_file"], path, "values_file")
          : json["values_file"],
    };
  },

  serialize(value: StartHelmConversionRunRequest): any {
    return {
      ...extraProperties(value, [
        "chartPath",
        "egress",
        "engine",
        "ref",
        "repositoryId",
        "valuesFile",
      ]),
      chart_path: value.chartPath,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      engine: HelmConversionEngineSerializer.serialize(value.engine),
      ref: value.ref,
      repository_id: value.repositoryId,
      values_file: value.valuesFile,
    };
  },
};
