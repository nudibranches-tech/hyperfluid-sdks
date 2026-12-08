// this file is @generated

import { type InstancePage, InstancePageSerializer } from "../models/instancePage.js";
import {
  type ObjectInstance,
  ObjectInstanceSerializer,
} from "../models/objectInstance.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface OntologyObjectTypesInstancesListOptions {
  /** Page size (1–200, default 50) */
  limit?: number | undefined;
  /** Rows to skip (default 0) */
  offset?: number | undefined;
}

/** The query and header parameters of `retrieveLink`. */
export interface OntologyObjectTypesInstancesRetrieveLinkOptions {
  /** Page size (1–200, default 50) */
  limit?: number | undefined;
  /** Rows to skip (default 0) */
  offset?: number | undefined;
}

/**
 * The ontology object types instances operations, reached through the client's `ontology.objectTypes.instances`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OntologyObjectTypesInstances {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * A page of an object type's instances (real rows of its backing table).
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    objectTypeId: string,
    options?: OntologyObjectTypesInstancesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<InstancePage, ObjectInstance> {
    return new PagePromise<InstancePage, ObjectInstance>(
      {
        style: "offset",
        items: (page) => page.instances,
        hasMore: (page) => page.hasMore,
        fetch: (offset) =>
          this.#list(
            organizationId,
            objectTypeId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #list(
    organizationId: string,
    objectTypeId: string,
    options?: OntologyObjectTypesInstancesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<InstancePage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(this.requestCtx, InstancePageSerializer.parse, requestOptions);
  }

  /** One instance by its primary-key value. */
  public retrieve(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectInstance> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setPathParam("primary_key", primaryKey);
    return request.send(this.requestCtx, ObjectInstanceSerializer.parse, requestOptions);
  }

  /**
   * Instances reachable from one instance across a link type — the graph
   * traversal (e.g. a patient's encounters). Resolves the link direction, reads
   * the join value off the source instance, then queries the other side.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public retrieveLink(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    linkTypeId: string,
    options?: OntologyObjectTypesInstancesRetrieveLinkOptions,
    requestOptions?: RequestOptions
  ): PagePromise<InstancePage, ObjectInstance> {
    return new PagePromise<InstancePage, ObjectInstance>(
      {
        style: "offset",
        items: (page) => page.instances,
        hasMore: (page) => page.hasMore,
        fetch: (offset) =>
          this.#retrieveLink(
            organizationId,
            objectTypeId,
            primaryKey,
            linkTypeId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #retrieveLink(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    linkTypeId: string,
    options?: OntologyObjectTypesInstancesRetrieveLinkOptions,
    requestOptions?: RequestOptions
  ): APIPromise<InstancePage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setPathParam("primary_key", primaryKey);
    request.setStyledPathParam("link_type_id", linkTypeId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(this.requestCtx, InstancePageSerializer.parse, requestOptions);
  }
}
