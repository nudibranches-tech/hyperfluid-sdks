// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkstationRepositoryResponse,
  WorkstationRepositoryResponseSerializer,
} from "./workstationRepositoryResponse.js";
/** Result of adding a repository to a workstation. */
export interface AddWorkstationRepositoryResponse {
  /**
   * Whether the repository was cloned into the running pod straight away.
   * `false` means the workstation was not running (or the clone failed, e.g.
   * egress down) — the declared state is saved either way and the entrypoint
   * clones it on the pod's next start.
   */
  cloned: boolean;
  /** Clone failure detail when `cloned` is false and the pod was reachable. */
  message?: string | null | undefined;
  repository: WorkstationRepositoryResponse;
}

/** Converts `AddWorkstationRepositoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddWorkstationRepositoryResponseSerializer = {
  parse(json: any, path = "$"): AddWorkstationRepositoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cloned", "message", "repository"]),
      cloned: decodeBoolean(json["cloned"], path, "cloned"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      repository: WorkstationRepositoryResponseSerializer.parse(
        json["repository"],
        decodePath(path, "repository")
      ),
    };
  },

  serialize(value: AddWorkstationRepositoryResponse): any {
    return {
      ...extraProperties(value, ["cloned", "message", "repository"]),
      cloned: value.cloned,
      message: value.message,
      repository: WorkstationRepositoryResponseSerializer.serialize(value.repository),
    };
  },
};
