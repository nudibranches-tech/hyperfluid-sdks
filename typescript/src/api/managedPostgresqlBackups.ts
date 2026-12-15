// this file is @generated

import {
  type CreateManagedPostgresqlBackupCrdRequestBody,
  CreateManagedPostgresqlBackupCrdRequestBodySerializer,
} from "../models/createManagedPostgresqlBackupCrdRequestBody.js";
import {
  type ManagedPostgresqlBackupCrdResponse,
  ManagedPostgresqlBackupCrdResponseSerializer,
} from "../models/managedPostgresqlBackupCrdResponse.js";
import {
  type ManagedPostgresqlBackupResponse,
  ManagedPostgresqlBackupResponseSerializer,
} from "../models/managedPostgresqlBackupResponse.js";
import type { ManagedPostgresqlBackupSort } from "../models/managedPostgresqlBackupSort.js";
import {
  type ManagedPostgresqlBackupsPage,
  ManagedPostgresqlBackupsPageSerializer,
} from "../models/managedPostgresqlBackupsPage.js";
import type { SortDir } from "../models/sortDir.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrganizationManagedPostgresqlBackups`. */
export interface ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions {
  /** Zero-based page index. */
  page?: number | undefined;
  /** Page size (max 50). */
  limit?: number | undefined;
  /**
   * Column to order by. Absent keeps the default, newest backup first
   * (`created_at` descending).
   */
  sort?: ManagedPostgresqlBackupSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The managed postgresql backups operations, reached through the client's `managedPostgresqlBackups`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgresqlBackups {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}`. */
  public retrieve(
    organizationId: string,
    backupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlBackupResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_id", backupId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlBackupResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    backupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlBackupCrdResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_id", backupId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlBackupCrdResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    backupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("backup_id", backupId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listOrganizationManagedPostgresqlBackups(
    organizationId: string,
    managedPostgresqlId: string,
    options?: ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ManagedPostgresqlBackupsPage, ManagedPostgresqlBackupResponse> {
    return new PagePromise<ManagedPostgresqlBackupsPage, ManagedPostgresqlBackupResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listOrganizationManagedPostgresqlBackups(
            organizationId,
            managedPostgresqlId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listOrganizationManagedPostgresqlBackups(
    organizationId: string,
    managedPostgresqlId: string,
    options?: ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlBackupsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlBackupsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd`. */
  public createCrd(
    organizationId: string,
    managedPostgresqlId: string,
    createManagedPostgresqlBackupCrdRequestBody: CreateManagedPostgresqlBackupCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlBackupResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setBody(
      CreateManagedPostgresqlBackupCrdRequestBodySerializer.serialize(
        createManagedPostgresqlBackupCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      ManagedPostgresqlBackupResponseSerializer.parse,
      requestOptions
    );
  }
}
