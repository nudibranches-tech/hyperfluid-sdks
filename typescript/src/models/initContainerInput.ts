// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * One init container: runs to completion before the app's main container
 * starts.
 */
export interface InitContainerInput {
  /** Arguments passed to the entrypoint. */
  args?: string[] | undefined;
  /** Entrypoint. Overrides the image ENTRYPOINT when non-empty. */
  command?: string[] | undefined;
  /**
   * Image repository. Omit along with `image_tag` to run the app's own
   * image, the common case for a setup step that reuses the app's own
   * binary/CLI.
   */
  imageRepository?: string | null | undefined;
  /** Image tag. Must be set together with `image_repository`. */
  imageTag?: string | null | undefined;
  /**
   * Inherit the app's resolved environment (plain + secret-backed).
   * Defaults to true.
   */
  inheritEnv?: boolean | undefined;
  /**
   * Mount the app's persistent volumes at their declared paths. Defaults
   * to true.
   */
  mountPersistence?: boolean | undefined;
  /**
   * Name: DNS-1123 label, unique within the app, and distinct from the
   * app's own container name.
   */
  name: string;
}

/** Converts `InitContainerInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const InitContainerInputSerializer = {
  parse(json: any, path = "$"): InitContainerInput {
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
      args:
        json["args"] != null
          ? decodeList(json["args"], path, "args", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      command:
        json["command"] != null
          ? decodeList(
              json["command"],
              path,
              "command",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      imageRepository:
        json["image_repository"] != null
          ? decodeString(json["image_repository"], path, "image_repository")
          : json["image_repository"],
      imageTag:
        json["image_tag"] != null
          ? decodeString(json["image_tag"], path, "image_tag")
          : json["image_tag"],
      inheritEnv:
        json["inherit_env"] != null
          ? decodeBoolean(json["inherit_env"], path, "inherit_env")
          : undefined,
      mountPersistence:
        json["mount_persistence"] != null
          ? decodeBoolean(json["mount_persistence"], path, "mount_persistence")
          : undefined,
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: InitContainerInput): any {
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
