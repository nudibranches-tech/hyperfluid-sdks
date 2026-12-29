// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/** Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`. */
export interface ForgejoRunnerStatusResponse {
  egress?: WorkloadEgressStatus | null | undefined;
  /** Human-readable status message (last error or transition reason). */
  message?: string | null | undefined;
  /**
   * Name of the Pod currently managed by the platform.  `null` before the
   * Pod is created or after it is deleted.
   */
  observedPod?: string | null | undefined;
  /**
   * Current lifecycle phase string (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`,
   * `"Failed"`). `null` until the platform has reported it.
   */
  phase?: string | null | undefined;
  /** Whether the runner has successfully registered with its Forgejo instance. */
  registered: boolean;
}

/** Converts `ForgejoRunnerStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgejoRunnerStatusResponseSerializer = {
  parse(json: any, path = "$"): ForgejoRunnerStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "message",
        "observed_pod",
        "phase",
        "registered",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      observedPod:
        json["observed_pod"] != null
          ? decodeString(json["observed_pod"], path, "observed_pod")
          : json["observed_pod"],
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      registered: decodeBoolean(json["registered"], path, "registered"),
    };
  },

  serialize(value: ForgejoRunnerStatusResponse): any {
    return {
      ...extraProperties(value, [
        "egress",
        "message",
        "observedPod",
        "phase",
        "registered",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressStatusSerializer.serialize(value.egress)
          : value.egress,
      message: value.message,
      observed_pod: value.observedPod,
      phase: value.phase,
      registered: value.registered,
    };
  },
};
