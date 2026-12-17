// this file is @generated

import {
  type AbortManagedPostgresqlImportUploadRequestBody,
  AbortManagedPostgresqlImportUploadRequestBodySerializer,
} from "../models/abortManagedPostgresqlImportUploadRequestBody.js";
import {
  type CompleteManagedPostgresqlImportUploadRequestBody,
  CompleteManagedPostgresqlImportUploadRequestBodySerializer,
} from "../models/completeManagedPostgresqlImportUploadRequestBody.js";
import {
  type CreateManagedPostgresqlImportCrdRequestBody,
  CreateManagedPostgresqlImportCrdRequestBodySerializer,
} from "../models/createManagedPostgresqlImportCrdRequestBody.js";
import {
  type ManagedPostgresqlImportCrdResponse,
  ManagedPostgresqlImportCrdResponseSerializer,
} from "../models/managedPostgresqlImportCrdResponse.js";
import {
  type ManagedPostgresqlImportLogsResponse,
  ManagedPostgresqlImportLogsResponseSerializer,
} from "../models/managedPostgresqlImportLogsResponse.js";
import {
  type ManagedPostgresqlImportResponse,
  ManagedPostgresqlImportResponseSerializer,
} from "../models/managedPostgresqlImportResponse.js";
import type { ManagedPostgresqlImportSort } from "../models/managedPostgresqlImportSort.js";
import {
  type ManagedPostgresqlImportsPage,
  ManagedPostgresqlImportsPageSerializer,
} from "../models/managedPostgresqlImportsPage.js";
import {
  type PrepareManagedPostgresqlImportUploadRequestBody,
  PrepareManagedPostgresqlImportUploadRequestBodySerializer,
} from "../models/prepareManagedPostgresqlImportUploadRequestBody.js";
import {
  type PrepareManagedPostgresqlImportUploadResponse,
  PrepareManagedPostgresqlImportUploadResponseSerializer,
} from "../models/prepareManagedPostgresqlImportUploadResponse.js";
import type { SortDir } from "../models/sortDir.js";
import {
  type UploadManagedPostgresqlImportResponse,
  UploadManagedPostgresqlImportResponseSerializer,
} from "../models/uploadManagedPostgresqlImportResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { UploadBody } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface ManagedPostgresqlImportsListLogsOptions {
  /** Number of trailing lines to return per container (default 500, at most 5000). */
  tailLines?: number | undefined;
}

/** The query and header parameters of `listOrganizationManagedPostgresqlImports`. */
export interface ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions {
  /** Zero-based page index. */
  page?: number | undefined;
  /** Page size (max 50). */
  limit?: number | undefined;
  /**
   * Column to order by. Absent keeps the default, newest import first
   * (`created_at` descending).
   */
  sort?: ManagedPostgresqlImportSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/** The query and header parameters of `upload`. */
export interface ManagedPostgresqlImportsUploadOptions {
  /** One of the instance's harbor's buckets, where the file is staged. */
  bucketName: string;
  /**
   * Name of the file being uploaded. Sanitised server-side: the returned
   * `file_name` is what the object key actually carries.
   */
  fileName: string;
  /**
   * Exact size of the body in bytes (at most 2 GiB). A body that turns out
   * longer or shorter is refused and nothing is kept.
   */
  sizeBytes: number;
}

/**
 * The managed postgresql imports operations, reached through the client's `managedPostgresqlImports`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgresqlImports {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}`. */
  public retrieve(
    organizationId: string,
    importId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlImportResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("import_id", importId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlImportResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    importId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlImportCrdResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("import_id", importId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlImportCrdResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    importId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("import_id", importId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs`. */
  public listLogs(
    organizationId: string,
    importId: string,
    options?: ManagedPostgresqlImportsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlImportLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("import_id", importId, "simple", false);
    request.setQueryParam("tail_lines", options?.tailLines);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlImportLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listOrganizationManagedPostgresqlImports(
    organizationId: string,
    managedPostgresqlId: string,
    options?: ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ManagedPostgresqlImportsPage, ManagedPostgresqlImportResponse> {
    return new PagePromise<ManagedPostgresqlImportsPage, ManagedPostgresqlImportResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listOrganizationManagedPostgresqlImports(
            organizationId,
            managedPostgresqlId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listOrganizationManagedPostgresqlImports(
    organizationId: string,
    managedPostgresqlId: string,
    options?: ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlImportsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports"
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
      ManagedPostgresqlImportsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart`. */
  public importsAbortMultipartOrganizationManagedPostgresql(
    organizationId: string,
    managedPostgresqlId: string,
    abortManagedPostgresqlImportUploadRequestBody: AbortManagedPostgresqlImportUploadRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setBody(
      AbortManagedPostgresqlImportUploadRequestBodySerializer.serialize(
        abortManagedPostgresqlImportUploadRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart`. */
  public completeUpload(
    organizationId: string,
    managedPostgresqlId: string,
    completeManagedPostgresqlImportUploadRequestBody: CompleteManagedPostgresqlImportUploadRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setBody(
      CompleteManagedPostgresqlImportUploadRequestBodySerializer.serialize(
        completeManagedPostgresqlImportUploadRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd`. */
  public createCrd(
    organizationId: string,
    managedPostgresqlId: string,
    createManagedPostgresqlImportCrdRequestBody: CreateManagedPostgresqlImportCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlImportResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setBody(
      CreateManagedPostgresqlImportCrdRequestBodySerializer.serialize(
        createManagedPostgresqlImportCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      ManagedPostgresqlImportResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload`. */
  public importsPrepareUploadOrganizationManagedPostgresql(
    organizationId: string,
    managedPostgresqlId: string,
    prepareManagedPostgresqlImportUploadRequestBody: PrepareManagedPostgresqlImportUploadRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<PrepareManagedPostgresqlImportUploadResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setBody(
      PrepareManagedPostgresqlImportUploadRequestBodySerializer.serialize(
        prepareManagedPostgresqlImportUploadRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      PrepareManagedPostgresqlImportUploadResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload`. */
  public upload(
    organizationId: string,
    managedPostgresqlId: string,
    body: UploadBody,
    options: ManagedPostgresqlImportsUploadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<UploadManagedPostgresqlImportResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam(
      "managed_postgresql_id",
      managedPostgresqlId,
      "simple",
      false
    );
    request.setQueryParam("bucket_name", options.bucketName);
    request.setQueryParam("file_name", options.fileName);
    request.setQueryParam("size_bytes", options.sizeBytes);
    request.setUploadBody(body);
    return request.send(
      this.requestCtx,
      UploadManagedPostgresqlImportResponseSerializer.parse,
      requestOptions
    );
  }
}
