// this file is @generated

import {
  type HarborBudgetResponse,
  HarborBudgetResponseSerializer,
} from "../models/harborBudgetResponse.js";
import {
  type HarborBudgetsResponse,
  HarborBudgetsResponseSerializer,
} from "../models/harborBudgetsResponse.js";
import {
  type HarborStorageBudget,
  HarborStorageBudgetSerializer,
} from "../models/harborStorageBudget.js";
import {
  type StorageLimitMatrix,
  StorageLimitMatrixSerializer,
} from "../models/storageLimitMatrix.js";
import {
  type VolumeBackendListing,
  VolumeBackendListingSerializer,
} from "../models/volumeBackendListing.js";
import type { VolumeProduct } from "../models/volumeProduct.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface VolumeBackendsListOptions {
  /**
   * Harbor id. Absent: every backend granted to the organization, each
   * with the harbors its grant restricts it to.
   */
  harbor?: string | undefined;
  /**
   * Keep only the backends whose declared modes serve this product, and
   * report its default. Absent: no mode filter and no default.
   */
  product?: VolumeProduct | undefined;
}

/**
 * The volume backends operations, reached through the client's `volumeBackends`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VolumeBackends {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The storage budget of one harbor. */
  public retrieveOrganizationHarborStorageBudget(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborBudgetResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      HarborBudgetResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set the storage budget of a harbor, replacing any previous one.
   *
   * Each cell must be at most the organization's effective limit at the same
   * level (an absent or unlimited organization level allows any budget);
   * budgets may add up to more than the organization's limit. `-1` is
   * unlimited. The budget bounds the harbor in the locked admission of every
   * create and, through the operator, as a per-class `ResourceQuota` in the
   * harbor namespace.
   */
  public updateOrganizationHarborStorageBudget(
    organizationId: string,
    harborId: string,
    harborStorageBudget: HarborStorageBudget,
    requestOptions?: RequestOptions
  ): APIPromise<HarborBudgetResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(HarborStorageBudgetSerializer.serialize(harborStorageBudget));
    return request.send(
      this.requestCtx,
      HarborBudgetResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Remove the storage budget of a harbor: it shares the organization's limits
   * again. Volumes already there are untouched.
   */
  public deleteOrganizationHarborStorageBudget(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Every storage budget of the organization. */
  public listOrganizationStorageBudgets(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborBudgetsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage-budgets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      HarborBudgetsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The organization's granular storage limits, usage and harbor budgets.
   *
   * One cell per backend, per counted product and per (backend, product) pair
   * that has a limit or a volume, plus `max_volume_gb` and `max_volumes`. A
   * cell over its limit (a limit lowered below what is in use) is flagged
   * `over_limit`: nothing is deleted, the cell just cannot grow.
   */
  public listOrganizationStorageLimits(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StorageLimitMatrix> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage-limits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      StorageLimitMatrixSerializer.parse,
      requestOptions
    );
  }

  /**
   * The volume backends the organization may use.
   *
   * Backends that are not `Ready` are listed with `ready: false`; a create
   * naming one is refused. Under the `Off` catalogue mode the list is the
   * same and `default` is `null`.
   */
  public list(
    organizationId: string,
    options?: VolumeBackendsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeBackendListing> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/volume-backends"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("harbor", options?.harbor);
    request.setQueryParam("product", options?.product);
    return request.send(
      this.requestCtx,
      VolumeBackendListingSerializer.parse,
      requestOptions
    );
  }
}
