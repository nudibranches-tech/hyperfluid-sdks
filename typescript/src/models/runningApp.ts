// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RunningVolume, RunningVolumeSerializer } from "./runningVolume.js";
/** What runs in an environment, read from its app (never from the release it should run). */
export interface RunningApp {
  /** The platform URL of the app. */
  endpoint?: string | null | undefined;
  healthPath?: string | null | undefined;
  imageDigest?: string | null | undefined;
  imageRepository: string;
  imageTag: string;
  /** The primary port (`http`), else the first. */
  port?: number | null | undefined;
  /** The app is reachable from the internet. */
  public: boolean;
  /**
   * When the app last became ready or stopped being ready, as its status records it; absent
   * when it records none.
   */
  readyChangedAt?: Date | null | undefined;
  /** The replicas that run its current spec and are ready. */
  readyReplicas: number;
  /** The replicas the app asks for. */
  replicas: number;
  volumes: RunningVolume[];
}

/** Converts `RunningApp` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunningAppSerializer = {
  parse(json: any, path = "$"): RunningApp {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "endpoint",
        "health_path",
        "image_digest",
        "image_repository",
        "image_tag",
        "port",
        "public",
        "ready_changed_at",
        "ready_replicas",
        "replicas",
        "volumes",
      ]),
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      healthPath:
        json["health_path"] != null
          ? decodeString(json["health_path"], path, "health_path")
          : json["health_path"],
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      imageRepository: decodeString(json["image_repository"], path, "image_repository"),
      imageTag: decodeString(json["image_tag"], path, "image_tag"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      public: decodeBoolean(json["public"], path, "public"),
      readyChangedAt:
        json["ready_changed_at"] != null
          ? decodeDateTime(json["ready_changed_at"], path, "ready_changed_at")
          : json["ready_changed_at"],
      readyReplicas: decodeInteger(json["ready_replicas"], path, "ready_replicas"),
      replicas: decodeInteger(json["replicas"], path, "replicas"),
      volumes: decodeList(
        json["volumes"],
        path,
        "volumes",
        (item: any, p: string, i: number) =>
          RunningVolumeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RunningApp): any {
    return {
      ...extraProperties(value, [
        "endpoint",
        "healthPath",
        "imageDigest",
        "imageRepository",
        "imageTag",
        "port",
        "public",
        "readyChangedAt",
        "readyReplicas",
        "replicas",
        "volumes",
      ]),
      endpoint: value.endpoint,
      health_path: value.healthPath,
      image_digest: value.imageDigest,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      port: value.port,
      public: value.public,
      ready_changed_at: value.readyChangedAt,
      ready_replicas: value.readyReplicas,
      replicas: value.replicas,
      volumes: value.volumes.map((item: any) => RunningVolumeSerializer.serialize(item)),
    };
  },
};
