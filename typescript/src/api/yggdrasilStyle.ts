// this file is @generated

import { type CatalogStyle, CatalogStyleSerializer } from "../models/catalogStyle.js";
import { type ImportStyle, ImportStyleSerializer } from "../models/importStyle.js";
import { type PublishStyle, PublishStyleSerializer } from "../models/publishStyle.js";
import {
  type SaveStyleDraft,
  SaveStyleDraftSerializer,
} from "../models/saveStyleDraft.js";
import {
  type SetStyleEditors,
  SetStyleEditorsSerializer,
} from "../models/setStyleEditors.js";
import { type SetStyleLogo, SetStyleLogoSerializer } from "../models/setStyleLogo.js";
import {
  type StyleHistoryEntry,
  StyleHistoryEntrySerializer,
} from "../models/styleHistoryEntry.js";
import { type StyleImport, StyleImportSerializer } from "../models/styleImport.js";
import { type StyleVersion, StyleVersionSerializer } from "../models/styleVersion.js";
import { decodeList, decodeMap, decodePath } from "../decode.js";
import { YggdrasilStyleVersions } from "./yggdrasilStyleVersions.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `export`. */
export interface YggdrasilStyleExportOptions {
  /** A published version; absent, the draft. */
  version?: number | undefined;
}

/** The query and header parameters of `deleteLogo`. */
export interface YggdrasilStyleDeleteLogoOptions {
  /** The revision of the Style the caller saw. */
  revision: number;
}

/**
 * The yggdrasil style operations, reached through the client's `yggdrasil.style`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilStyle {
  private _versions?: YggdrasilStyleVersions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The versions operations. */
  public get versions(): YggdrasilStyleVersions {
    this._versions ??= new YggdrasilStyleVersions(this.requestCtx);
    return this._versions;
  }

  /**
   * The catalog's Style: the draft, the latest version, the contrast of the draft and what the
   * caller may do (`can_edit_style`, `can_name_editors`).
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogStyle> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, CatalogStyleSerializer.parse, requestOptions);
  }

  /**
   * Save the draft's values, as the caller saw it at `revision`. A save that changes nothing keeps
   * the revision.
   */
  public update(
    organizationId: string,
    harborId: string,
    saveStyleDraft: SaveStyleDraft,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogStyle> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SaveStyleDraftSerializer.serialize(saveStyleDraft));
    return request.send(this.requestCtx, CatalogStyleSerializer.parse, requestOptions);
  }

  /**
   * Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
   * only.
   */
  public updateEditors(
    organizationId: string,
    harborId: string,
    setStyleEditors: SetStyleEditors,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogStyle> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/editors"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SetStyleEditorsSerializer.serialize(setStyleEditors));
    return request.send(this.requestCtx, CatalogStyleSerializer.parse, requestOptions);
  }

  /** The Style as a design tokens document (DTCG 2025.10): a published version, or the draft. */
  public export(
    organizationId: string,
    harborId: string,
    options?: YggdrasilStyleExportOptions,
    requestOptions?: RequestOptions
  ): APIPromise<{ [key: string]: unknown }> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/export"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("version", options?.version);
    return request.send(
      this.requestCtx,
      (json: any) => decodeMap(json, "$", undefined, (entry: any) => entry),
      requestOptions
    );
  }

  /** Who did what to the Style, newest first, the last 100 changes. */
  public listHistory(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StyleHistoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          StyleHistoryEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
   * with its path.
   */
  public import(
    organizationId: string,
    harborId: string,
    importStyle: ImportStyle,
    requestOptions?: RequestOptions
  ): APIPromise<StyleImport> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/import"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(ImportStyleSerializer.serialize(importStyle));
    return request.send(this.requestCtx, StyleImportSerializer.parse, requestOptions);
  }

  /** Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content. */
  public updateLogo(
    organizationId: string,
    harborId: string,
    setStyleLogo: SetStyleLogo,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogStyle> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SetStyleLogoSerializer.serialize(setStyleLogo));
    return request.send(this.requestCtx, CatalogStyleSerializer.parse, requestOptions);
  }

  /** Remove the draft's logo. */
  public deleteLogo(
    organizationId: string,
    harborId: string,
    options: YggdrasilStyleDeleteLogoOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogStyle> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("revision", options.revision);
    return request.send(this.requestCtx, CatalogStyleSerializer.parse, requestOptions);
  }

  /**
   * Publish the draft as the next version. The contrast of every pair `components.css` paints is
   * checked first.
   */
  public publish(
    organizationId: string,
    harborId: string,
    publishStyle: PublishStyle,
    requestOptions?: RequestOptions
  ): APIPromise<StyleVersion> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/publish"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(PublishStyleSerializer.serialize(publishStyle));
    return request.send(this.requestCtx, StyleVersionSerializer.parse, requestOptions);
  }
}
