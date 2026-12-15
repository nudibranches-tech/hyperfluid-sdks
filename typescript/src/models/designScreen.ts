// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DesignComponent, DesignComponentSerializer } from "./designComponent.js";
import { type DesignState, DesignStateSerializer } from "./designState.js";
import { type JourneyStepRef, JourneyStepRefSerializer } from "./journeyStepRef.js";
/** A Screen of the Spec with everything the Design tab says of it. */
export interface DesignScreen {
  components: DesignComponent[];
  /** Renders that failed. */
  failed: number;
  /** The feature it belongs to (the folder of `specs/`). */
  feature?: string | null | undefined;
  /** Findings over every state and width. */
  findings: number;
  id: string;
  journeys: JourneyStepRef[];
  /** The item key (`<product>/screen/s1`). */
  key: string;
  look?: string | null | undefined;
  path?: string | null | undefined;
  purpose: string;
  /** Role ids. */
  roles: string[];
  /** Need, Example, Access and Rule ids. */
  serves: string[];
  states: DesignState[];
  title: string;
  widths: number[];
}

/** Converts `DesignScreen` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignScreenSerializer = {
  parse(json: any, path = "$"): DesignScreen {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "components",
        "failed",
        "feature",
        "findings",
        "id",
        "journeys",
        "key",
        "look",
        "path",
        "purpose",
        "roles",
        "serves",
        "states",
        "title",
        "widths",
      ]),
      components: decodeList(
        json["components"],
        path,
        "components",
        (item: any, p: string, i: number) =>
          DesignComponentSerializer.parse(item, decodePath(p, i))
      ),
      failed: decodeInteger(json["failed"], path, "failed"),
      feature:
        json["feature"] != null
          ? decodeString(json["feature"], path, "feature")
          : json["feature"],
      findings: decodeInteger(json["findings"], path, "findings"),
      id: decodeString(json["id"], path, "id"),
      journeys: decodeList(
        json["journeys"],
        path,
        "journeys",
        (item: any, p: string, i: number) =>
          JourneyStepRefSerializer.parse(item, decodePath(p, i))
      ),
      key: decodeString(json["key"], path, "key"),
      look:
        json["look"] != null ? decodeString(json["look"], path, "look") : json["look"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      purpose: decodeString(json["purpose"], path, "purpose"),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      serves: decodeList(
        json["serves"],
        path,
        "serves",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      states: decodeList(
        json["states"],
        path,
        "states",
        (item: any, p: string, i: number) =>
          DesignStateSerializer.parse(item, decodePath(p, i))
      ),
      title: decodeString(json["title"], path, "title"),
      widths: decodeList(
        json["widths"],
        path,
        "widths",
        (item: any, p: string, i: number) => decodeInteger(item, p, i)
      ),
    };
  },

  serialize(value: DesignScreen): any {
    return {
      ...extraProperties(value, [
        "components",
        "failed",
        "feature",
        "findings",
        "id",
        "journeys",
        "key",
        "look",
        "path",
        "purpose",
        "roles",
        "serves",
        "states",
        "title",
        "widths",
      ]),
      components: value.components.map((item: any) =>
        DesignComponentSerializer.serialize(item)
      ),
      failed: value.failed,
      feature: value.feature,
      findings: value.findings,
      id: value.id,
      journeys: value.journeys.map((item: any) =>
        JourneyStepRefSerializer.serialize(item)
      ),
      key: value.key,
      look: value.look,
      path: value.path,
      purpose: value.purpose,
      roles: value.roles,
      serves: value.serves,
      states: value.states.map((item: any) => DesignStateSerializer.serialize(item)),
      title: value.title,
      widths: value.widths,
    };
  },
};
