// this file is @generated

import {
  type AcceptEgressOfferRequest,
  AcceptEgressOfferRequestSerializer,
} from "../models/acceptEgressOfferRequest.js";
import {
  type DroppedDestinationDto,
  DroppedDestinationDtoSerializer,
} from "../models/droppedDestinationDto.js";
import {
  type EgressManagerDto,
  EgressManagerDtoSerializer,
} from "../models/egressManagerDto.js";
import {
  type EgressModeResponse,
  EgressModeResponseSerializer,
} from "../models/egressModeResponse.js";
import type { EgressProtocolDto } from "../models/egressProtocolDto.js";
import {
  type ExplainEgressResponse,
  ExplainEgressResponseSerializer,
} from "../models/explainEgressResponse.js";
import {
  type HarborEgressResponse,
  HarborEgressResponseSerializer,
} from "../models/harborEgressResponse.js";
import {
  type OrganizationEgressResponse,
  OrganizationEgressResponseSerializer,
} from "../models/organizationEgressResponse.js";
import {
  type SetHarborEgressRequest,
  SetHarborEgressRequestSerializer,
} from "../models/setHarborEgressRequest.js";
import {
  type SetOrganizationEgressRequest,
  SetOrganizationEgressRequestSerializer,
} from "../models/setOrganizationEgressRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { EgressLists } from "./egressLists.js";
import { EgressReviews } from "./egressReviews.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveExplain`. */
export interface EgressRetrieveExplainOptions {
  host?: string | undefined;
  cidr?: string | undefined;
  port?: number | undefined;
  protocol?: EgressProtocolDto | undefined;
  harborId?: string | undefined;
}

/** The query and header parameters of `listDropped`. */
export interface EgressListDroppedOptions {
  /** Default 86400 (one day), at most 30 days. */
  sinceSecs?: number | undefined;
}

/**
 * The egress operations, reached through the client's `egress`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Egress {
  private _lists?: EgressLists;
  private _reviews?: EgressReviews;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The lists operations. */
  public get lists(): EgressLists {
    this._lists ??= new EgressLists(this.requestCtx);
    return this._lists;
  }

  /** The reviews operations. */
  public get reviews(): EgressReviews {
    this._reviews ??= new EgressReviews(this.requestCtx);
    return this._reviews;
  }

  /**
   * The organization's egress list: what it keeps of the platform's, the
   * offers it does not hold yet, and what the platform opened for it alone.
   */
  public getOrganizationEgress(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationEgressResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrganizationEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** Follow the platform, or keep an own list within what the platform opens. */
  public setOrganizationEgress(
    organizationId: string,
    setOrganizationEgressRequest: SetOrganizationEgressRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationEgressResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      SetOrganizationEgressRequestSerializer.serialize(setOrganizationEgressRequest)
    );
    return request.send(
      this.requestCtx,
      OrganizationEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Would this destination be allowed? `allowed`, `not_in_environment` (the
   * organization holds it, the environment's own list does not),
   * `not_allowed_by_organization` (the platform offers it: a reviewer may
   * accept it), or `not_offered_by_platform` (it needs the cockpit).
   */
  public retrieveExplain(
    organizationId: string,
    options?: EgressRetrieveExplainOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ExplainEgressResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/egress/explain"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("host", options?.host);
    request.setQueryParam("cidr", options?.cidr);
    request.setQueryParam("port", options?.port);
    request.setQueryParam("protocol", options?.protocol);
    request.setQueryParam("harbor_id", options?.harborId);
    return request.send(
      this.requestCtx,
      ExplainEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** The resolved tenant egress mode of the installation (set in the cockpit only). */
  public retrieveMode(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressModeResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/egress/mode"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      EgressModeResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Enable an offered platform rule for the organization: a reference to it
   * is appended to the organization's list.
   */
  public acceptOffer(
    organizationId: string,
    platformRule: string,
    acceptEgressOfferRequest: AcceptEgressOfferRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationEgressResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/egress/offers/{platform_rule}/accept"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("platform_rule", platformRule);
    request.setBody(
      AcceptEgressOfferRequestSerializer.serialize(acceptEgressOfferRequest)
    );
    return request.send(
      this.requestCtx,
      OrganizationEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** The environment's egress list and its egress lists. */
  public getHarborEgress(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborEgressResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      HarborEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** Follow the organization, or keep an own list within the organization's. */
  public setHarborEgress(
    organizationId: string,
    harborId: string,
    setHarborEgressRequest: SetHarborEgressRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HarborEgressResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SetHarborEgressRequestSerializer.serialize(setHarborEgressRequest));
    return request.send(
      this.requestCtx,
      HarborEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The destinations the environment's workloads were refused, from the
   * network map. Like the network map, only the flows of resources the caller
   * may read are listed; the pods no resource owns only to a caller who may
   * read the environment's service links.
   */
  public listDropped(
    organizationId: string,
    harborId: string,
    options?: EgressListDroppedOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DroppedDestinationDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/dropped"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("since_secs", options?.sinceSecs);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DroppedDestinationDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Who manages the environment's egress lists. */
  public listManagers(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressManagerDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/managers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EgressManagerDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
