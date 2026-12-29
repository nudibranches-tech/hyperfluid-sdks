// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdApplicationDetail,
  ArgocdApplicationDetailSerializer,
} from "./argocdApplicationDetail.js";
import {
  type ArgocdUnresolvedReason,
  ArgocdUnresolvedReasonSerializer,
} from "./argocdUnresolvedReason.js";
import {
  type ContainerAppArgocdState,
  ContainerAppArgocdStateSerializer,
} from "./containerAppArgocdState.js";

export interface ContainerAppArgocdResponse {
  application?: ArgocdApplicationDetail | null | undefined;
  state: ContainerAppArgocdState | (string & {});
  /** Name of the Argo CD application that tracks this app. Absent when none does. */
  trackedInstance?: string | null | undefined;
  unresolvedReason?: (ArgocdUnresolvedReason | (string & {})) | null | undefined;
}

/** Converts `ContainerAppArgocdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppArgocdResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppArgocdResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "application",
        "state",
        "tracked_instance",
        "unresolved_reason",
      ]),
      application:
        json["application"] != null
          ? ArgocdApplicationDetailSerializer.parse(
              json["application"],
              decodePath(path, "application")
            )
          : json["application"],
      state: ContainerAppArgocdStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      trackedInstance:
        json["tracked_instance"] != null
          ? decodeString(json["tracked_instance"], path, "tracked_instance")
          : json["tracked_instance"],
      unresolvedReason:
        json["unresolved_reason"] != null
          ? ArgocdUnresolvedReasonSerializer.parse(
              json["unresolved_reason"],
              decodePath(path, "unresolved_reason")
            )
          : json["unresolved_reason"],
    };
  },

  serialize(value: ContainerAppArgocdResponse): any {
    return {
      ...extraProperties(value, [
        "application",
        "state",
        "trackedInstance",
        "unresolvedReason",
      ]),
      application:
        value.application != null
          ? ArgocdApplicationDetailSerializer.serialize(value.application)
          : value.application,
      state: ContainerAppArgocdStateSerializer.serialize(value.state),
      tracked_instance: value.trackedInstance,
      unresolved_reason:
        value.unresolvedReason != null
          ? ArgocdUnresolvedReasonSerializer.serialize(value.unresolvedReason)
          : value.unresolvedReason,
    };
  },
};
