// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface PatchVirtualMachineCrdRequestBody {
  /** Optional description (DB-only, not stored in CRD). */
  description?: string | null | undefined;
  /**
   * Set to `true` to detach the installation media of a VM installed from
   * an installer image. Takes effect at the next restart.
   */
  removeInstallMedia?: boolean | null | undefined;
  /** Set to `true` to start the VM, `false` to stop it. */
  running?: boolean | null | undefined;
  /** User-defined tags (DB-only, not stored in CRD). */
  tags?: string[] | null | undefined;
}

/** Converts `PatchVirtualMachineCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchVirtualMachineCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchVirtualMachineCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "remove_install_media",
        "running",
        "tags",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      removeInstallMedia:
        json["remove_install_media"] != null
          ? decodeBoolean(json["remove_install_media"], path, "remove_install_media")
          : json["remove_install_media"],
      running:
        json["running"] != null
          ? decodeBoolean(json["running"], path, "running")
          : json["running"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchVirtualMachineCrdRequestBody): any {
    return {
      ...extraProperties(value, ["description", "removeInstallMedia", "running", "tags"]),
      description: value.description,
      remove_install_media: value.removeInstallMedia,
      running: value.running,
      tags: value.tags,
    };
  },
};
