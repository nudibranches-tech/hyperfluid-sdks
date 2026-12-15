// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DesignRender, DesignRenderSerializer } from "./designRender.js";
import { type DiffStatus, DiffStatusSerializer } from "./diffStatus.js";
import { type RenderFinding, RenderFindingSerializer } from "./renderFinding.js";
/** One row of Change › Design. */
export interface DesignDiffRow {
  after?: DesignRender | null | undefined;
  before?: DesignRender | null | undefined;
  changed: boolean;
  findingsFixed: RenderFinding[];
  findingsNew: RenderFinding[];
  screenId: string;
  screenKey: string;
  state: string;
  status: DiffStatus | (string & {});
  width: number;
}

/** Converts `DesignDiffRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignDiffRowSerializer = {
  parse(json: any, path = "$"): DesignDiffRow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "after",
        "before",
        "changed",
        "findings_fixed",
        "findings_new",
        "screen_id",
        "screen_key",
        "state",
        "status",
        "width",
      ]),
      after:
        json["after"] != null
          ? DesignRenderSerializer.parse(json["after"], decodePath(path, "after"))
          : json["after"],
      before:
        json["before"] != null
          ? DesignRenderSerializer.parse(json["before"], decodePath(path, "before"))
          : json["before"],
      changed: decodeBoolean(json["changed"], path, "changed"),
      findingsFixed: decodeList(
        json["findings_fixed"],
        path,
        "findings_fixed",
        (item: any, p: string, i: number) =>
          RenderFindingSerializer.parse(item, decodePath(p, i))
      ),
      findingsNew: decodeList(
        json["findings_new"],
        path,
        "findings_new",
        (item: any, p: string, i: number) =>
          RenderFindingSerializer.parse(item, decodePath(p, i))
      ),
      screenId: decodeString(json["screen_id"], path, "screen_id"),
      screenKey: decodeString(json["screen_key"], path, "screen_key"),
      state: decodeString(json["state"], path, "state"),
      status: DiffStatusSerializer.parse(json["status"], decodePath(path, "status")),
      width: decodeInteger(json["width"], path, "width"),
    };
  },

  serialize(value: DesignDiffRow): any {
    return {
      ...extraProperties(value, [
        "after",
        "before",
        "changed",
        "findingsFixed",
        "findingsNew",
        "screenId",
        "screenKey",
        "state",
        "status",
        "width",
      ]),
      after:
        value.after != null ? DesignRenderSerializer.serialize(value.after) : value.after,
      before:
        value.before != null
          ? DesignRenderSerializer.serialize(value.before)
          : value.before,
      changed: value.changed,
      findings_fixed: value.findingsFixed.map((item: any) =>
        RenderFindingSerializer.serialize(item)
      ),
      findings_new: value.findingsNew.map((item: any) =>
        RenderFindingSerializer.serialize(item)
      ),
      screen_id: value.screenId,
      screen_key: value.screenKey,
      state: value.state,
      status: DiffStatusSerializer.serialize(value.status),
      width: value.width,
    };
  },
};
