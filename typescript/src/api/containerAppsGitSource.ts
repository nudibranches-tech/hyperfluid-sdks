// this file is @generated

import { ContainerAppsGitSourceContainerApps } from "./containerAppsGitSourceContainerApps.js";
import { ContainerAppsGitSourceHarbors } from "./containerAppsGitSourceHarbors.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The container apps git source operations, reached through the client's `containerAppsGitSource`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsGitSource {
  private _containerApps?: ContainerAppsGitSourceContainerApps;
  private _harbors?: ContainerAppsGitSourceHarbors;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The container apps operations. */
  public get containerApps(): ContainerAppsGitSourceContainerApps {
    this._containerApps ??= new ContainerAppsGitSourceContainerApps(this.requestCtx);
    return this._containerApps;
  }

  /** The harbors operations. */
  public get harbors(): ContainerAppsGitSourceHarbors {
    this._harbors ??= new ContainerAppsGitSourceHarbors(this.requestCtx);
    return this._harbors;
  }
}
