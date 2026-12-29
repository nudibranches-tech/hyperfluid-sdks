// this file is @generated

import {
  type BackupTargetCrdSpecResponse,
  BackupTargetCrdSpecResponseSerializer,
} from "../models/backupTargetCrdSpecResponse.js";
import {
  type BackupTargetResponse,
  BackupTargetResponseSerializer,
} from "../models/backupTargetResponse.js";
import {
  type BackupTargetVolumePointsResponse,
  BackupTargetVolumePointsResponseSerializer,
} from "../models/backupTargetVolumePointsResponse.js";
import {
  type CreateBackupTargetCrdRequestBody,
  CreateBackupTargetCrdRequestBodySerializer,
} from "../models/createBackupTargetCrdRequestBody.js";
import {
  type PatchBackupTargetCrdRequestBody,
  PatchBackupTargetCrdRequestBodySerializer,
} from "../models/patchBackupTargetCrdRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface BackupTargetsListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The backup targets operations, reached through the client's `backupTargets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class BackupTargets {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}`. */
  public retrieve(
    organizationId: string,
    backupTargetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BackupTargetResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_target_id", backupTargetId, "simple", false);
    return request.send(
      this.requestCtx,
      BackupTargetResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    backupTargetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BackupTargetCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_target_id", backupTargetId, "simple", false);
    return request.send(
      this.requestCtx,
      BackupTargetCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    backupTargetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_target_id", backupTargetId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd`. */
  public updateCrd(
    organizationId: string,
    backupTargetId: string,
    patchBackupTargetCrdRequestBody: PatchBackupTargetCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_target_id", backupTargetId, "simple", false);
    request.setBody(
      PatchBackupTargetCrdRequestBodySerializer.serialize(patchBackupTargetCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points`. */
  public listVolumePoints(
    organizationId: string,
    backupTargetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BackupTargetVolumePointsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_target_id", backupTargetId, "simple", false);
    return request.send(
      this.requestCtx,
      BackupTargetVolumePointsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: BackupTargetsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BackupTargetResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          BackupTargetResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createBackupTargetCrdRequestBody: CreateBackupTargetCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<BackupTargetResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateBackupTargetCrdRequestBodySerializer.serialize(
        createBackupTargetCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      BackupTargetResponseSerializer.parse,
      requestOptions
    );
  }
}
