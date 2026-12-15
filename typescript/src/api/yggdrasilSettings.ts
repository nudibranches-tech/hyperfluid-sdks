// this file is @generated

import {
  type CatalogSettings,
  CatalogSettingsSerializer,
} from "../models/catalogSettings.js";
import {
  type SettingsHistoryEntry,
  SettingsHistoryEntrySerializer,
} from "../models/settingsHistoryEntry.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil settings operations, reached through the client's `yggdrasil.settings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilSettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The catalog's preset, AI model and run limits. */
  public retrieve(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogSettings> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, CatalogSettingsSerializer.parse, requestOptions);
  }

  /**
   * Save the preset, the AI model and the run limits of the catalog.
   *
   * Only a holder of `GroupUpdate` does: they choose the preset and the model, and
   * the key behind it, that every writer of the catalog then spends. The model's key is a console
   * secret named by id: it must exist, be org-scoped and `plaintext` (422 `model.secret_id: ...`
   * otherwise), and no route ever returns its value. A new model's key is then shown to its
   * provider once (a cheap authenticated read, never a generation): 422 `model.secret_id: the
   * provider refused this key` when it refuses it; a provider that could not be asked does not
   * stop the save, and `GET …/yggdrasil/readiness` says the key was not checked. A body without
   * `model` removes the model.
   */
  public update(
    organizationId: string,
    harborId: string,
    catalogSettings: CatalogSettings,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogSettings> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CatalogSettingsSerializer.serialize(catalogSettings));
    return request.send(this.requestCtx, CatalogSettingsSerializer.parse, requestOptions);
  }

  /**
   * Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
   * newest first, the last 100 saves.
   */
  public listHistory(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SettingsHistoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SettingsHistoryEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
