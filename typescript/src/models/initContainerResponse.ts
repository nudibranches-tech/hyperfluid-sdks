// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/** One init container, as returned to the UI. */
export interface InitContainerResponse {
  args: string[];
  command: string[];
  /** `None` when this init container follows the app's own image. */
  imageRepository?: string | null | undefined;
  imageTag?: string | null | undefined;
  inheritEnv: boolean;
  mountPersistence: boolean;
  name: string;
}

/** Converts `InitContainerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const InitContainerResponseSerializer = {
  parse(json: any, path = "$"): InitContainerResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "args",
        "command",
        "image_repository",
        "image_tag",
        "inherit_env",
        "mount_persistence",
        "name",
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
      imageRepository:
        json["image_repository"] != null
          ? decodeString(json["image_repository"], path, "image_repository")
          : json["image_repository"],
      imageTag:
        json["image_tag"] != null
          ? decodeString(json["image_tag"], path, "image_tag")
          : json["image_tag"],
      inheritEnv: decodeBoolean(json["inherit_env"], path, "inherit_env"),
      mountPersistence: decodeBoolean(
        json["mount_persistence"],
        path,
        "mount_persistence"
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: InitContainerResponse): any {
    return {
      ...extraProperties(value, [
        "args",
        "command",
        "imageRepository",
        "imageTag",
        "inheritEnv",
        "mountPersistence",
        "name",
      ]),
      args: value.args,
      command: value.command,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      inherit_env: value.inheritEnv,
      mount_persistence: value.mountPersistence,
      name: value.name,
    };
  },
};
