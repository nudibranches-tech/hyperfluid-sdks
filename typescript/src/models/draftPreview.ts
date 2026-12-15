// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in the
 * caller's own Builder workstation while it works, framed through the workstation preview
 * (`/api/dev/workstations/{id}/preview-authorize/{port}`, owner-scoped). Labelled a draft: only
 * Staging and Production run images the platform built.
 */
export interface DraftPreview {
  /**
   * The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
   * Builder keeps the app running.
   */
  port: number;
  /** The workstation runs: the port can be asked whether it listens yet. */
  ready: boolean;
  /** The caller's Builder workstation of the product. */
  workstationId: string;
}

/** Converts `DraftPreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftPreviewSerializer = {
  parse(json: any, path = "$"): DraftPreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["port", "ready", "workstation_id"]),
      port: decodeInteger(json["port"], path, "port"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
    };
  },

  serialize(value: DraftPreview): any {
    return {
      ...extraProperties(value, ["port", "ready", "workstationId"]),
      port: value.port,
      ready: value.ready,
      workstation_id: value.workstationId,
    };
  },
};
