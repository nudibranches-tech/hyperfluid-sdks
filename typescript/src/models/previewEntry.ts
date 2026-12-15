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
import { type ChangeStatus, ChangeStatusSerializer } from "./changeStatus.js";
import { type PlaceAppView, PlaceAppViewSerializer } from "./placeAppView.js";
import {
  type PlaceResourceView,
  PlaceResourceViewSerializer,
} from "./placeResourceView.js";
import { type PreviewPowerView, PreviewPowerViewSerializer } from "./previewPowerView.js";
/** A Preview as the Deployments tab and the Change header list it. */
export interface PreviewEntry {
  /** The app's name: `<slug>-c<n>`. */
  appSlug: string;
  /**
   * Every app it runs, one per part; empty for a Preview of before parts, whose one app is
   * `container_app_id`.
   */
  apps?: PlaceAppView[] | undefined;
  /** The Build the Preview runs. */
  buildId?: string | null | undefined;
  /** The caller may press Start now. */
  canStart: boolean;
  /** The caller may press Stop now. */
  canStop: boolean;
  changeId: string;
  changeStatus: ChangeStatus | (string & {});
  /** The container app that serves it (its page in Container apps). */
  containerAppId?: string | null | undefined;
  number: number;
  /**
   * Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without
   * any.
   */
  resources?: PlaceResourceView[] | undefined;
  state: PreviewPowerView;
  title: string;
  url?: string | null | undefined;
}

/** Converts `PreviewEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewEntrySerializer = {
  parse(json: any, path = "$"): PreviewEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_slug",
        "apps",
        "build_id",
        "can_start",
        "can_stop",
        "change_id",
        "change_status",
        "container_app_id",
        "number",
        "resources",
        "state",
        "title",
        "url",
      ]),
      appSlug: decodeString(json["app_slug"], path, "app_slug"),
      apps:
        json["apps"] != null
          ? decodeList(json["apps"], path, "apps", (item: any, p: string, i: number) =>
              PlaceAppViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      canStart: decodeBoolean(json["can_start"], path, "can_start"),
      canStop: decodeBoolean(json["can_stop"], path, "can_stop"),
      changeId: decodeString(json["change_id"], path, "change_id"),
      changeStatus: ChangeStatusSerializer.parse(
        json["change_status"],
        decodePath(path, "change_status")
      ),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      number: decodeInteger(json["number"], path, "number"),
      resources:
        json["resources"] != null
          ? decodeList(
              json["resources"],
              path,
              "resources",
              (item: any, p: string, i: number) =>
                PlaceResourceViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      state: PreviewPowerViewSerializer.parse(json["state"], decodePath(path, "state")),
      title: decodeString(json["title"], path, "title"),
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
    };
  },

  serialize(value: PreviewEntry): any {
    return {
      ...extraProperties(value, [
        "appSlug",
        "apps",
        "buildId",
        "canStart",
        "canStop",
        "changeId",
        "changeStatus",
        "containerAppId",
        "number",
        "resources",
        "state",
        "title",
        "url",
      ]),
      app_slug: value.appSlug,
      apps:
        value.apps != null
          ? value.apps.map((item: any) => PlaceAppViewSerializer.serialize(item))
          : undefined,
      build_id: value.buildId,
      can_start: value.canStart,
      can_stop: value.canStop,
      change_id: value.changeId,
      change_status: ChangeStatusSerializer.serialize(value.changeStatus),
      container_app_id: value.containerAppId,
      number: value.number,
      resources:
        value.resources != null
          ? value.resources.map((item: any) =>
              PlaceResourceViewSerializer.serialize(item)
            )
          : undefined,
      state: PreviewPowerViewSerializer.serialize(value.state),
      title: value.title,
      url: value.url,
    };
  },
};
