// this file is @generated

import {
  type CreateVolumeBackupRequest,
  CreateVolumeBackupRequestSerializer,
} from "../models/createVolumeBackupRequest.js";
import {
  type CreateVolumeRestoreRequest,
  CreateVolumeRestoreRequestSerializer,
} from "../models/createVolumeRestoreRequest.js";
import {
  type ForgeAlignmentResponse,
  ForgeAlignmentResponseSerializer,
} from "../models/forgeAlignmentResponse.js";
import {
  type VolumeBackupCoverageResponse,
  VolumeBackupCoverageResponseSerializer,
} from "../models/volumeBackupCoverageResponse.js";
import {
  type VolumeBackupResponse,
  VolumeBackupResponseSerializer,
} from "../models/volumeBackupResponse.js";
import type { VolumeBackupSourceKind } from "../models/volumeBackupSourceKind.js";
import {
  type VolumeRestoreResponse,
  VolumeRestoreResponseSerializer,
} from "../models/volumeRestoreResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationHarborVolumeBackupAlignment`. */
export interface VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions {
  /** The forge's app. */
  consumerName: string;
}

/** The query and header parameters of `listOrganizationHarborVolumeBackupCoverage`. */
export interface VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions {
  sourceKind?: VolumeBackupSourceKind | undefined;
  sourceName?: string | undefined;
}

/** The query and header parameters of `list`. */
export interface VolumeBackupsListOptions {
  sourceKind?: VolumeBackupSourceKind | undefined;
  sourceName?: string | undefined;
  claimName?: string | undefined;
}

/** The query and header parameters of `listOrganizationHarborVolumeRestores`. */
export interface VolumeBackupsListOrganizationHarborVolumeRestoresOptions {
  consumerKind?: VolumeBackupSourceKind | undefined;
  consumerName?: string | undefined;
}

/**
 * The volume backups operations, reached through the client's `volumeBackups`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VolumeBackups {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Which of the source control forge's restore points its database can come back to: the
   * database's archive window, the points inside it and the newest of them, the one to propose.
   */
  public retrieveOrganizationHarborVolumeBackupAlignment(
    organizationId: string,
    harborId: string,
    options: VolumeBackupsRetrieveOrganizationHarborVolumeBackupAlignmentOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ForgeAlignmentResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-alignment"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("consumer_name", options.consumerName);
    return request.send(
      this.requestCtx,
      ForgeAlignmentResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The backup state of the environment's live volumes: coverage, last success, next run and
   * point count. Filter by app or workstation for its Backups tab.
   */
  public listOrganizationHarborVolumeBackupCoverage(
    organizationId: string,
    harborId: string,
    options?: VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeBackupCoverageResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backup-coverage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("source_kind", options?.sourceKind);
    request.setQueryParam("source_name", options?.sourceName);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          VolumeBackupCoverageResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * The environment's restore points, newest first, deleted apps' and workstations' included.
   *
   * History groups by volume name: a volume deleted and re-created under the same name keeps its
   * earlier points. Another user's workstation points appear only to a caller holding
   * `volume_backup:manage_workspaces`, and that read is audited.
   */
  public list(
    organizationId: string,
    harborId: string,
    options?: VolumeBackupsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeBackupResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("source_kind", options?.sourceKind);
    request.setQueryParam("source_name", options?.sourceName);
    request.setQueryParam("claim_name", options?.claimName);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          VolumeBackupResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Back up a volume now. `202`: the operator takes the point; poll it until it is no longer
   * `in_flight`. `409` while a point of the volume is in flight or the volume is not backed up.
   * A workstation's volume needs its owner, or `volume_backup:manage_workspaces` (audited).
   */
  public create(
    organizationId: string,
    harborId: string,
    createVolumeBackupRequest: CreateVolumeBackupRequest,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeBackupResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateVolumeBackupRequestSerializer.serialize(createVolumeBackupRequest)
    );
    return request.send(
      this.requestCtx,
      VolumeBackupResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One restore point. Another user's workstation point is `403` without
   * `volume_backup:manage_workspaces`; with it, the read is audited.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeBackupResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-backups/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      VolumeBackupResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The environment's restores, newest first: running, finished and failed ones.
   *
   * A workstation's restore is the user's who asked; another user's appears only to a caller
   * holding `volume_backup:manage_workspaces`, and that read is audited.
   */
  public listOrganizationHarborVolumeRestores(
    organizationId: string,
    harborId: string,
    options?: VolumeBackupsListOrganizationHarborVolumeRestoresOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeRestoreResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("consumer_kind", options?.consumerKind);
    request.setQueryParam("consumer_name", options?.consumerName);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          VolumeRestoreResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Restores a restore point. `202`: the operator does the work; poll the restore until it is
   * no longer `in_flight`.
   *
   * `InPlace` replaces the volume of the stopped app the point was taken from (`409` while it
   * runs). With `align_database`, the source control forge's volume and database come back to
   * the point's time together; the restore stops and restarts the forge itself, and needs
   * `app_instance:update` on its `AppInstance` (`409` when the database's archive does not reach
   * the point, naming the newest point it reaches). `NewClaim` creates a new volume: a new persistence entry of an app (`volume_name`), a
   * new app, or a new workstation. It also needs `container_app:update` on an existing app, and
   * the create permission of a new app or workstation. A workstation's point is its owner's, or
   * `volume_backup:manage_workspaces`' (audited). An app's point restored into another app also
   * needs `container_app:update` on the source app, and the points of the source control forge
   * and of template-installed apps only go back to their own app. `409` for a point that is not complete, a
   * volume another restore still holds, or a volume name already in use; `429` past the
   * environment's daily limit of restores.
   */
  public createOrganizationHarborVolumeRestore(
    organizationId: string,
    harborId: string,
    createVolumeRestoreRequest: CreateVolumeRestoreRequest,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeRestoreResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateVolumeRestoreRequestSerializer.serialize(createVolumeRestoreRequest)
    );
    return request.send(
      this.requestCtx,
      VolumeRestoreResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One restore. Another user's workstation restore is `403` without
   * `volume_backup:manage_workspaces`; with it, the read is audited.
   */
  public retrieveOrganizationHarborVolumeRestore(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeRestoreResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      VolumeRestoreResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Releases the hold of a failed restore: "start with an empty volume". Only a restore that
   * failed after the old volume was deleted, and kept the volume held, can be released (`409`
   * otherwise); the operator then lets the app create the volume empty. The release is audited.
   */
  public deleteOrganizationHarborVolumeRestore(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volume-restores/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
