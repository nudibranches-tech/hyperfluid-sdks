// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): DevWorkstationStatusResponse {
    return {
      ...extraProperties(json, [
        "message",
        "phase",
        "pod_name",
        "pod_namespace",
        "template_ref",
      ]),
      message: json["message"],
      phase: json["phase"],
      podName: json["pod_name"],
      podNamespace: json["pod_namespace"],
      templateRef: json["template_ref"],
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
