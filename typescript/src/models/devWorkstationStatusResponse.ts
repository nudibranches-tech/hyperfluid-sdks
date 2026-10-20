// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DevWorkstationStatusResponse {
  message?: string | null | undefined;
  phase: string;
  podName?: string | null | undefined;
  podNamespace?: string | null | undefined;
  /**
   * `WorkstationTemplate` name the workstation was created from. `None` =
   * platform default base.
   */
  templateRef?: string | null | undefined;
}

/** Converts `DevWorkstationStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationStatusResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "message",
        "phase",
        "pod_name",
        "pod_namespace",
        "template_ref",
      ]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: decodeString(json["phase"], path, "phase"),
      podName:
        json["pod_name"] != null
          ? decodeString(json["pod_name"], path, "pod_name")
          : json["pod_name"],
      podNamespace:
        json["pod_namespace"] != null
          ? decodeString(json["pod_namespace"], path, "pod_namespace")
          : json["pod_namespace"],
      templateRef:
        json["template_ref"] != null
          ? decodeString(json["template_ref"], path, "template_ref")
          : json["template_ref"],
    };
  },

  serialize(value: DevWorkstationStatusResponse): any {
    return {
      ...extraProperties(value, [
        "message",
        "phase",
        "podName",
        "podNamespace",
        "templateRef",
      ]),
      message: value.message,
      phase: value.phase,
      pod_name: value.podName,
      pod_namespace: value.podNamespace,
      template_ref: value.templateRef,
    };
  },
};
