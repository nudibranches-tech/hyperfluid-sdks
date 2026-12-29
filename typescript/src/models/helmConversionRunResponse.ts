// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type HelmConversionDeliveryResponse,
  HelmConversionDeliveryResponseSerializer,
} from "./helmConversionDeliveryResponse.js";
import {
  type HelmConversionEngine,
  HelmConversionEngineSerializer,
} from "./helmConversionEngine.js";
import {
  type HelmConversionLedgerResponse,
  HelmConversionLedgerResponseSerializer,
} from "./helmConversionLedgerResponse.js";
import {
  type HelmConversionRenderResponse,
  HelmConversionRenderResponseSerializer,
} from "./helmConversionRenderResponse.js";
import {
  type HelmConversionRunFailureReason,
  HelmConversionRunFailureReasonSerializer,
} from "./helmConversionRunFailureReason.js";
import {
  type HelmConversionRunState,
  HelmConversionRunStateSerializer,
} from "./helmConversionRunState.js";
import {
  type HelmConversionUsageResponse,
  HelmConversionUsageResponseSerializer,
} from "./helmConversionUsageResponse.js";
import {
  type HelmConversionValidationErrors,
  HelmConversionValidationErrorsSerializer,
} from "./helmConversionValidationErrors.js";
/**
 * A run, as the console reports it. Ids, enums, timestamps, counts and what
 * the platform reported; the ledger and the validation errors are the two
 * pieces of text that came from the pod.
 */
export interface HelmConversionRunResponse {
  branch: string;
  bundleAccepted: boolean;
  chartPath: string;
  /**
   * The bundle was converted against another version of the platform's resource definitions than
   * this console's.
   */
  crdSkew?: boolean | null | undefined;
  createdAt: Date;
  deadlineAt: Date;
  deliver: boolean;
  delivery?: HelmConversionDeliveryResponse | null | undefined;
  engine?: (HelmConversionEngine | (string & {})) | null | undefined;
  failureReason?: (HelmConversionRunFailureReason | (string & {})) | null | undefined;
  finishedAt?: Date | null | undefined;
  harborId: string;
  id: string;
  ledger?: HelmConversionLedgerResponse | null | undefined;
  /** The model the environment chose, if it did. */
  model?: string | null | undefined;
  /** The concrete model the platform resolved. */
  modelResolved?: string | null | undefined;
  organizationId: string;
  outputDir: string;
  /** The platform's last reported phase. */
  phase?: string | null | undefined;
  ref: string;
  render?: HelmConversionRenderResponse | null | undefined;
  /** Absent once the registration was deleted. */
  repositoryId?: string | null | undefined;
  requestedBy: string;
  sourceCommit?: string | null | undefined;
  startedAt?: Date | null | undefined;
  status: HelmConversionRunState | (string & {});
  usage?: HelmConversionUsageResponse | null | undefined;
  validationErrors?: HelmConversionValidationErrors | null | undefined;
  valuesFile?: string | null | undefined;
}

/** Converts `HelmConversionRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionRunResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "branch",
        "bundle_accepted",
        "chart_path",
        "crd_skew",
        "created_at",
        "deadline_at",
        "deliver",
        "delivery",
        "engine",
        "failure_reason",
        "finished_at",
        "harbor_id",
        "id",
        "ledger",
        "model",
        "model_resolved",
        "organization_id",
        "output_dir",
        "phase",
        "ref",
        "render",
        "repository_id",
        "requested_by",
        "source_commit",
        "started_at",
        "status",
        "usage",
        "validation_errors",
        "values_file",
      ]),
      branch: decodeString(json["branch"], path, "branch"),
      bundleAccepted: decodeBoolean(json["bundle_accepted"], path, "bundle_accepted"),
      chartPath: decodeString(json["chart_path"], path, "chart_path"),
      crdSkew:
        json["crd_skew"] != null
          ? decodeBoolean(json["crd_skew"], path, "crd_skew")
          : json["crd_skew"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      deadlineAt: decodeDateTime(json["deadline_at"], path, "deadline_at"),
      deliver: decodeBoolean(json["deliver"], path, "deliver"),
      delivery:
        json["delivery"] != null
          ? HelmConversionDeliveryResponseSerializer.parse(
              json["delivery"],
              decodePath(path, "delivery")
            )
          : json["delivery"],
      engine:
        json["engine"] != null
          ? HelmConversionEngineSerializer.parse(
              json["engine"],
              decodePath(path, "engine")
            )
          : json["engine"],
      failureReason:
        json["failure_reason"] != null
          ? HelmConversionRunFailureReasonSerializer.parse(
              json["failure_reason"],
              decodePath(path, "failure_reason")
            )
          : json["failure_reason"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      ledger:
        json["ledger"] != null
          ? HelmConversionLedgerResponseSerializer.parse(
              json["ledger"],
              decodePath(path, "ledger")
            )
          : json["ledger"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      modelResolved:
        json["model_resolved"] != null
          ? decodeString(json["model_resolved"], path, "model_resolved")
          : json["model_resolved"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outputDir: decodeString(json["output_dir"], path, "output_dir"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      ref: decodeString(json["ref"], path, "ref"),
      render:
        json["render"] != null
          ? HelmConversionRenderResponseSerializer.parse(
              json["render"],
              decodePath(path, "render")
            )
          : json["render"],
      repositoryId:
        json["repository_id"] != null
          ? decodeString(json["repository_id"], path, "repository_id")
          : json["repository_id"],
      requestedBy: decodeString(json["requested_by"], path, "requested_by"),
      sourceCommit:
        json["source_commit"] != null
          ? decodeString(json["source_commit"], path, "source_commit")
          : json["source_commit"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: HelmConversionRunStateSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      usage:
        json["usage"] != null
          ? HelmConversionUsageResponseSerializer.parse(
              json["usage"],
              decodePath(path, "usage")
            )
          : json["usage"],
      validationErrors:
        json["validation_errors"] != null
          ? HelmConversionValidationErrorsSerializer.parse(
              json["validation_errors"],
              decodePath(path, "validation_errors")
            )
          : json["validation_errors"],
      valuesFile:
        json["values_file"] != null
          ? decodeString(json["values_file"], path, "values_file")
          : json["values_file"],
    };
  },

  serialize(value: HelmConversionRunResponse): any {
    return {
      ...extraProperties(value, [
        "branch",
        "bundleAccepted",
        "chartPath",
        "crdSkew",
        "createdAt",
        "deadlineAt",
        "deliver",
        "delivery",
        "engine",
        "failureReason",
        "finishedAt",
        "harborId",
        "id",
        "ledger",
        "model",
        "modelResolved",
        "organizationId",
        "outputDir",
        "phase",
        "ref",
        "render",
        "repositoryId",
        "requestedBy",
        "sourceCommit",
        "startedAt",
        "status",
        "usage",
        "validationErrors",
        "valuesFile",
      ]),
      branch: value.branch,
      bundle_accepted: value.bundleAccepted,
      chart_path: value.chartPath,
      crd_skew: value.crdSkew,
      created_at: value.createdAt,
      deadline_at: value.deadlineAt,
      deliver: value.deliver,
      delivery:
        value.delivery != null
          ? HelmConversionDeliveryResponseSerializer.serialize(value.delivery)
          : value.delivery,
      engine:
        value.engine != null
          ? HelmConversionEngineSerializer.serialize(value.engine)
          : value.engine,
      failure_reason:
        value.failureReason != null
          ? HelmConversionRunFailureReasonSerializer.serialize(value.failureReason)
          : value.failureReason,
      finished_at: value.finishedAt,
      harbor_id: value.harborId,
      id: value.id,
      ledger:
        value.ledger != null
          ? HelmConversionLedgerResponseSerializer.serialize(value.ledger)
          : value.ledger,
      model: value.model,
      model_resolved: value.modelResolved,
      organization_id: value.organizationId,
      output_dir: value.outputDir,
      phase: value.phase,
      ref: value.ref,
      render:
        value.render != null
          ? HelmConversionRenderResponseSerializer.serialize(value.render)
          : value.render,
      repository_id: value.repositoryId,
      requested_by: value.requestedBy,
      source_commit: value.sourceCommit,
      started_at: value.startedAt,
      status: HelmConversionRunStateSerializer.serialize(value.status),
      usage:
        value.usage != null
          ? HelmConversionUsageResponseSerializer.serialize(value.usage)
          : value.usage,
      validation_errors:
        value.validationErrors != null
          ? HelmConversionValidationErrorsSerializer.serialize(value.validationErrors)
          : value.validationErrors,
      values_file: value.valuesFile,
    };
  },
};
