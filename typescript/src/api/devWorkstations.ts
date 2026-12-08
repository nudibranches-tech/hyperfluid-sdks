// this file is @generated

import {
  type CreateDevWorkstationRequest,
  CreateDevWorkstationRequestSerializer,
} from "../models/createDevWorkstationRequest.js";
import {
  type DevWorkstationEgressResponse,
  DevWorkstationEgressResponseSerializer,
} from "../models/devWorkstationEgressResponse.js";
import {
  type DevWorkstationResponse,
  DevWorkstationResponseSerializer,
} from "../models/devWorkstationResponse.js";
import {
  type UpdateDevWorkstationNetworkRequest,
  UpdateDevWorkstationNetworkRequestSerializer,
} from "../models/updateDevWorkstationNetworkRequest.js";
import {
  type UpdateDevWorkstationRequest,
  UpdateDevWorkstationRequestSerializer,
} from "../models/updateDevWorkstationRequest.js";
import {
  type UpdateWorkstationSkillRegistriesRequest,
  UpdateWorkstationSkillRegistriesRequestSerializer,
} from "../models/updateWorkstationSkillRegistriesRequest.js";
import {
  type WorkstationSkillRegistriesResponse,
  WorkstationSkillRegistriesResponseSerializer,
} from "../models/workstationSkillRegistriesResponse.js";
import { decodeList, decodePath } from "../decode.js";
import { DevWorkstationsTerminals } from "./devWorkstationsTerminals.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `deleteDevWorkstation`. */
export interface DevWorkstationsDeleteDevWorkstationOptions {
  /**
   * Delete the workstation without taking the final restore point of its workspace
   * (ADR-0063 D9). The workspace is lost with the workstation. Audited. Defaults to `false`.
   */
  skipFinalBackup?: boolean | undefined;
}

/**
 * The dev workstations operations, reached through the client's `devWorkstations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstations {
  private _terminals?: DevWorkstationsTerminals;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The terminals operations. */
  public get terminals(): DevWorkstationsTerminals {
    this._terminals ??= new DevWorkstationsTerminals(this.requestCtx);
    return this._terminals;
  }

  /** `GET /api/dev/workstations`. */
  public listDevWorkstations(
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationResponse[]> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DevWorkstationResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations`. */
  public createDevWorkstation(
    createDevWorkstationRequest: CreateDevWorkstationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationResponse> {
    const request = new HyperfluidRequest("POST", "/api/dev/workstations");

    request.setBody(
      CreateDevWorkstationRequestSerializer.serialize(createDevWorkstationRequest)
    );
    return request.send(
      this.requestCtx,
      DevWorkstationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}`. */
  public retrieveDevWorkstation(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationResponse> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DevWorkstationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}`. */
  public deleteDevWorkstation(
    id: string,
    options?: DevWorkstationsDeleteDevWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("DELETE", "/api/dev/workstations/{id}");

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("skip_final_backup", options?.skipFinalBackup);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/dev/workstations/{id}`. */
  public updateDevWorkstation(
    id: string,
    updateDevWorkstationRequest: UpdateDevWorkstationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationResponse> {
    const request = new HyperfluidRequest("PATCH", "/api/dev/workstations/{id}");

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      UpdateDevWorkstationRequestSerializer.serialize(updateDevWorkstationRequest)
    );
    return request.send(
      this.requestCtx,
      DevWorkstationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/egress`. */
  public retrieveDevWorkstationEgress(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationEgressResponse> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/egress");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DevWorkstationEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/dev/workstations/{id}/network`. */
  public updateDevWorkstationNetwork(
    id: string,
    updateDevWorkstationNetworkRequest: UpdateDevWorkstationNetworkRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationEgressResponse> {
    const request = new HyperfluidRequest("PATCH", "/api/dev/workstations/{id}/network");

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      UpdateDevWorkstationNetworkRequestSerializer.serialize(
        updateDevWorkstationNetworkRequest
      )
    );
    return request.send(
      this.requestCtx,
      DevWorkstationEgressResponseSerializer.parse,
      requestOptions
    );
  }

  /** The skill registries this workstation attaches, read straight off its CR. */
  public listDevWorkstationSkillRegistries(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationSkillRegistriesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/skill-registries"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      WorkstationSkillRegistriesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replace the workstation's attached skill registries.
   *
   * A replace, not a merge: the request carries the complete list, so an empty
   * one detaches everything. The operator watches the registry CRs and fans a
   * change out onto the workstations referencing them, so this patch is all the
   * console has to do — no pod restart, no ConfigMap written from here.
   *
   * Follows [`update_dev_workstation_network`]: owner-scoped, validate, patch the
   * CR, read the result back so the response reflects what the cluster now holds.
   */
  public updateDevWorkstationSkillRegistries(
    id: string,
    updateWorkstationSkillRegistriesRequest: UpdateWorkstationSkillRegistriesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationSkillRegistriesResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/dev/workstations/{id}/skill-registries"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      UpdateWorkstationSkillRegistriesRequestSerializer.serialize(
        updateWorkstationSkillRegistriesRequest
      )
    );
    return request.send(
      this.requestCtx,
      WorkstationSkillRegistriesResponseSerializer.parse,
      requestOptions
    );
  }
}
