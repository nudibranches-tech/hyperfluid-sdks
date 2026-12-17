// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlImportContainerLogs,
  ManagedPostgresqlImportContainerLogsSerializer,
} from "./managedPostgresqlImportContainerLogs.js";

export interface ManagedPostgresqlImportLogsResponse {
  /** `fetch` first, then `restore`. */
  containers: ManagedPostgresqlImportContainerLogs[];
  /** The import pod, absent while the Job has no pod or once it was reaped. */
  podName?: string | null | undefined;
}

/** Converts `ManagedPostgresqlImportLogsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportLogsResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportLogsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["containers", "pod_name"]),
      containers: decodeList(
        json["containers"],
        path,
        "containers",
        (item: any, p: string, i: number) =>
          ManagedPostgresqlImportContainerLogsSerializer.parse(item, decodePath(p, i))
      ),
      podName:
        json["pod_name"] != null
          ? decodeString(json["pod_name"], path, "pod_name")
          : json["pod_name"],
    };
  },

  serialize(value: ManagedPostgresqlImportLogsResponse): any {
    return {
      ...extraProperties(value, ["containers", "podName"]),
      containers: value.containers.map((item: any) =>
        ManagedPostgresqlImportContainerLogsSerializer.serialize(item)
      ),
      pod_name: value.podName,
    };
  },
};
