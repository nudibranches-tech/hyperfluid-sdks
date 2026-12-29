// this file is @generated

import {
  type CountSecretsResponse,
  CountSecretsResponseSerializer,
} from "../models/countSecretsResponse.js";
import {
  type CreateSecretRequestBody,
  CreateSecretRequestBodySerializer,
} from "../models/createSecretRequestBody.js";
import {
  type DeleteDirectoryResponse,
  DeleteDirectoryResponseSerializer,
} from "../models/deleteDirectoryResponse.js";
import {
  type ListSecretsResponse,
  ListSecretsResponseSerializer,
} from "../models/listSecretsResponse.js";
import {
  type SecretMetadataResponse,
  SecretMetadataResponseSerializer,
} from "../models/secretMetadataResponse.js";
import type { SecretOrigin } from "../models/secretOrigin.js";
import type { SecretSort } from "../models/secretSort.js";
import type { SecretType } from "../models/secretType.js";
import {
  type SecretValueResponse,
  SecretValueResponseSerializer,
} from "../models/secretValueResponse.js";
import type { SortDir } from "../models/sortDir.js";
import { type TagOptions, TagOptionsSerializer } from "../models/tagOptions.js";
import {
  type UpdateSecretRequestBody,
  UpdateSecretRequestBodySerializer,
} from "../models/updateSecretRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface SecretsListOptions {
  name?: string | undefined;
  /**
   * One tag to keep, the single-valued form of `tags`: a secret matches
   * when it carries this tag or any of `tags`.
   */
  tag?: string | undefined;
  /**
   * Folder to list (e.g. `my-app/staging`, trailing `/` optional): only the
   * secrets directly in it; its sub-folders come back as `common_prefixes`.
   */
  prefix?: string | undefined;
  secretType?: SecretType | undefined;
  /**
   * `user` keeps the secrets people created; `platform` keeps the
   * credentials provisioned for platform services (databases, object storage,
   * KV cache, mail). Omitted = both.
   */
  origin?: SecretOrigin | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
  /**
   * Column to order the secrets by. Absent keeps the default, by name.
   * Folders (`common_prefixes`) are not sorted by it.
   */
  sort?: SecretSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
  /**
   * Keep only the rows carrying at least one of these tags. Repeat the
   * parameter for several (`?tags=a&tags=b`). Absent, or only empty
   * values: no tag filter.
   */
  tags?: string[] | undefined;
}

/** The query and header parameters of `count`. */
export interface SecretsCountOptions {
  name?: string | undefined;
  /**
   * One tag to keep, the single-valued form of `tags`: a secret counts
   * when it carries this tag or any of `tags`.
   */
  tag?: string | undefined;
  /**
   * Folder to count (e.g. `my-app/staging`, trailing `/` optional): only the
   * secrets directly in it, not those of its sub-folders.
   */
  prefix?: string | undefined;
  secretType?: SecretType | undefined;
  /**
   * `user` counts the secrets people created; `platform` the credentials
   * provisioned for platform services. Omitted = both. Same filters, same semantics
   * as `list_secrets`'s `total`.
   */
  origin?: SecretOrigin | undefined;
  /**
   * Keep only the rows carrying at least one of these tags. Repeat the
   * parameter for several (`?tags=a&tags=b`). Absent, or only empty
   * values: no tag filter.
   */
  tags?: string[] | undefined;
}

/** The query and header parameters of `deleteDirectory`. */
export interface SecretsDeleteDirectoryOptions {
  /**
   * The hierarchical prefix whose secrets should be deleted. Must be
   * non-empty and end with `/` (e.g. `my-app/staging/`). Deletion is
   * recursive: every secret whose name starts with this prefix is removed.
   */
  prefix: string;
}

/** The query and header parameters of `listTags`. */
export interface SecretsListTagsOptions {
  /**
   * Folder whose secrets' tags to read (e.g. `my-app/staging`, trailing `/`
   * optional): only the secrets directly in it, as `list_secrets` lists
   * them. Ignored for a caller without org-wide `secret:read`, whose
   * listing is flat.
   */
  prefix?: string | undefined;
  secretType?: SecretType | undefined;
  /**
   * `user`: the tags of the secrets people created; `platform`: of the
   * credentials provisioned for platform services. Omitted = both.
   */
  origin?: SecretOrigin | undefined;
}

/**
 * The secrets operations, reached through the client's `secrets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Secrets {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/organizations/{organization_id}/secrets`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    options?: SecretsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ListSecretsResponse, SecretMetadataResponse> {
    return new PagePromise<ListSecretsResponse, SecretMetadataResponse>(
      {
        style: "offset",
        items: (page) => page.secrets,
        total: (page) => page.total,
        fetch: (offset) =>
          this.#list(organizationId, { ...options, offset: offset }, requestOptions),
      },
      options?.offset
    );
  }

  #list(
    organizationId: string,
    options?: SecretsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListSecretsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/secrets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("name", options?.name);
    request.setQueryParam("tag", options?.tag);
    request.setQueryParam("prefix", options?.prefix);
    request.setQueryParam("secret_type", options?.secretType);
    request.setQueryParam("origin", options?.origin);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setExplodedQueryParam("tags", options?.tags);
    return request.send(
      this.requestCtx,
      ListSecretsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/secrets`. */
  public create(
    organizationId: string,
    createSecretRequestBody: CreateSecretRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<SecretMetadataResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/secrets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateSecretRequestBodySerializer.serialize(createSecretRequestBody));
    return request.send(
      this.requestCtx,
      SecretMetadataResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/secrets/count`. */
  public count(
    organizationId: string,
    options?: SecretsCountOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CountSecretsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/secrets/count"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("name", options?.name);
    request.setQueryParam("tag", options?.tag);
    request.setQueryParam("prefix", options?.prefix);
    request.setQueryParam("secret_type", options?.secretType);
    request.setQueryParam("origin", options?.origin);
    request.setExplodedQueryParam("tags", options?.tags);
    return request.send(
      this.requestCtx,
      CountSecretsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/secrets/directory`. */
  public deleteDirectory(
    organizationId: string,
    options: SecretsDeleteDirectoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DeleteDirectoryResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/secrets/directory"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("prefix", options.prefix);
    return request.send(
      this.requestCtx,
      DeleteDirectoryResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/secrets/tags`. */
  public listTags(
    organizationId: string,
    options?: SecretsListTagsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<TagOptions> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/secrets/tags"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("prefix", options?.prefix);
    request.setQueryParam("secret_type", options?.secretType);
    request.setQueryParam("origin", options?.origin);
    return request.send(this.requestCtx, TagOptionsSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/secrets/{secret_id}`. */
  public retrieve(
    organizationId: string,
    secretId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SecretMetadataResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/secrets/{secret_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("secret_id", secretId, "simple", false);
    return request.send(
      this.requestCtx,
      SecretMetadataResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}`. */
  public update(
    organizationId: string,
    secretId: string,
    updateSecretRequestBody: UpdateSecretRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<SecretMetadataResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/secrets/{secret_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("secret_id", secretId, "simple", false);
    request.setBody(UpdateSecretRequestBodySerializer.serialize(updateSecretRequestBody));
    return request.send(
      this.requestCtx,
      SecretMetadataResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}`. */
  public delete(
    organizationId: string,
    secretId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/secrets/{secret_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("secret_id", secretId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value`. */
  public retrieveValue(
    organizationId: string,
    secretId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SecretValueResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/secrets/{secret_id}/value"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("secret_id", secretId, "simple", false);
    return request.send(
      this.requestCtx,
      SecretValueResponseSerializer.parse,
      requestOptions
    );
  }
}
