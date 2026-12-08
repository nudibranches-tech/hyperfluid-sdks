// this file is @generated

import {
  type RedTeamEnvironmentOverview,
  RedTeamEnvironmentOverviewSerializer,
} from "../models/redTeamEnvironmentOverview.js";
import {
  type RedTeamOrganizationOverview,
  RedTeamOrganizationOverviewSerializer,
} from "../models/redTeamOrganizationOverview.js";
import { RedTeamFindings } from "./redTeamFindings.js";
import { RedTeamRepositories } from "./redTeamRepositories.js";
import { RedTeamRuns } from "./redTeamRuns.js";
import { RedTeamSchedules } from "./redTeamSchedules.js";
import { RedTeamSettings } from "./redTeamSettings.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The red team operations, reached through the client's `redTeam`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeam {
  private _findings?: RedTeamFindings;
  private _repositories?: RedTeamRepositories;
  private _runs?: RedTeamRuns;
  private _schedules?: RedTeamSchedules;
  private _settings?: RedTeamSettings;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The findings operations. */
  public get findings(): RedTeamFindings {
    this._findings ??= new RedTeamFindings(this.requestCtx);
    return this._findings;
  }

  /** The repositories operations. */
  public get repositories(): RedTeamRepositories {
    this._repositories ??= new RedTeamRepositories(this.requestCtx);
    return this._repositories;
  }

  /** The runs operations. */
  public get runs(): RedTeamRuns {
    this._runs ??= new RedTeamRuns(this.requestCtx);
    return this._runs;
  }

  /** The schedules operations. */
  public get schedules(): RedTeamSchedules {
    this._schedules ??= new RedTeamSchedules(this.requestCtx);
    return this._schedules;
  }

  /** The settings operations. */
  public get settings(): RedTeamSettings {
    this._settings ??= new RedTeamSettings(this.requestCtx);
    return this._settings;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview`. */
  public getRedTeamEnvironmentOverview(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamEnvironmentOverview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamEnvironmentOverviewSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/red-team/overview`. */
  public getRedTeamOrganizationOverview(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamOrganizationOverview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/red-team/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamOrganizationOverviewSerializer.parse,
      requestOptions
    );
  }
}
