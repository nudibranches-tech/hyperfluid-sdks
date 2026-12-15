// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Persistence, PersistenceSerializer } from "./persistence.js";
/** What a release runs, copied into the release when it is built. */
export interface Runtime {
  args: string[];
  command: string[];
  /** The health check path; empty for a `job` part. */
  healthPath: string;
  /**
   * The manifest digest the image is pinned by (`sha256:…`), read from the registry by the
   * Build: the app runs `repository:tag@digest`, so a moved tag never changes what runs.
   */
  imageDigest?: string | null | undefined;
  imageRepository: string;
  imageTag: string;
  persistence?: Persistence | null | undefined;
  /** The port the part listens on; 0 for a `job` part, which listens on none. */
  port: number;
  /**
   * When a `job` part runs (its cron schedule): the app is a CronJob. Absent for a part that
   * serves, so the runtime of a `web`/`service` part (and every release hash before job parts)
   * stays byte-identical.
   */
  schedule?: string | null | undefined;
}

/** Converts `Runtime` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuntimeSerializer = {
  parse(json: any, path = "$"): Runtime {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "args",
        "command",
        "health_path",
        "image_digest",
        "image_repository",
        "image_tag",
        "persistence",
        "port",
        "schedule",
      ]),
      args: decodeList(json["args"], path, "args", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      command: decodeList(
        json["command"],
        path,
        "command",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      healthPath: decodeString(json["health_path"], path, "health_path"),
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      imageRepository: decodeString(json["image_repository"], path, "image_repository"),
      imageTag: decodeString(json["image_tag"], path, "image_tag"),
      persistence:
        json["persistence"] != null
          ? PersistenceSerializer.parse(
              json["persistence"],
              decodePath(path, "persistence")
            )
          : json["persistence"],
      port: decodeInteger(json["port"], path, "port"),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
    };
  },

  serialize(value: Runtime): any {
    return {
      ...extraProperties(value, [
        "args",
        "command",
        "healthPath",
        "imageDigest",
        "imageRepository",
        "imageTag",
        "persistence",
        "port",
        "schedule",
      ]),
      args: value.args,
      command: value.command,
      health_path: value.healthPath,
      image_digest: value.imageDigest,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      persistence:
        value.persistence != null
          ? PersistenceSerializer.serialize(value.persistence)
          : value.persistence,
      port: value.port,
      schedule: value.schedule,
    };
  },
};
