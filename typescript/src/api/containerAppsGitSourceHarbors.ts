// this file is @generated

import { ContainerAppsGitSourceHarborsContainerApps } from "./containerAppsGitSourceHarborsContainerApps.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The container apps git source harbors operations, reached through the client's `containerAppsGitSource.harbors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsGitSourceHarbors {
  private _containerApps?: ContainerAppsGitSourceHarborsContainerApps;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The container apps operations. */
  public get containerApps(): ContainerAppsGitSourceHarborsContainerApps {
    this._containerApps ??= new ContainerAppsGitSourceHarborsContainerApps(
      this.requestCtx
    );
    return this._containerApps;
  }
}
