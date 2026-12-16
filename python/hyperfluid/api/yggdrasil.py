# this file is @generated
"""Yggdrasil API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AppWake,
    Home,
    Inbox,
    PlanTaskStatus,
    PlanTaskStatusLiteral,
    PlanView,
    Portfolio,
    ProductDraftSlot,
    SavedProductDraft,
    SaveProductDraftRequest,
    SetupReadiness,
    TaskExecutor,
    Template,
    UpdateTaskRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)
from .yggdrasil_approval_rules import (
    AsyncYggdrasilApprovalRules,
    AsyncYggdrasilApprovalRulesWithRawResponse,
    YggdrasilApprovalRules,
    YggdrasilApprovalRulesWithRawResponse,
)
from .yggdrasil_assist import (
    AsyncYggdrasilAssist,
    AsyncYggdrasilAssistWithRawResponse,
    YggdrasilAssist,
    YggdrasilAssistWithRawResponse,
)
from .yggdrasil_builds import (
    AsyncYggdrasilBuilds,
    AsyncYggdrasilBuildsWithRawResponse,
    YggdrasilBuilds,
    YggdrasilBuildsWithRawResponse,
)
from .yggdrasil_changes import (
    AsyncYggdrasilChanges,
    AsyncYggdrasilChangesWithRawResponse,
    YggdrasilChanges,
    YggdrasilChangesWithRawResponse,
)
from .yggdrasil_drafts import (
    AsyncYggdrasilDrafts,
    AsyncYggdrasilDraftsWithRawResponse,
    YggdrasilDrafts,
    YggdrasilDraftsWithRawResponse,
)
from .yggdrasil_nodes import (
    AsyncYggdrasilNodes,
    AsyncYggdrasilNodesWithRawResponse,
    YggdrasilNodes,
    YggdrasilNodesWithRawResponse,
)
from .yggdrasil_products import (
    AsyncYggdrasilProducts,
    AsyncYggdrasilProductsWithRawResponse,
    YggdrasilProducts,
    YggdrasilProductsWithRawResponse,
)
from .yggdrasil_releases import (
    AsyncYggdrasilReleases,
    AsyncYggdrasilReleasesWithRawResponse,
    YggdrasilReleases,
    YggdrasilReleasesWithRawResponse,
)
from .yggdrasil_runs import (
    AsyncYggdrasilRuns,
    AsyncYggdrasilRunsWithRawResponse,
    YggdrasilRuns,
    YggdrasilRunsWithRawResponse,
)
from .yggdrasil_settings import (
    AsyncYggdrasilSettings,
    AsyncYggdrasilSettingsWithRawResponse,
    YggdrasilSettings,
    YggdrasilSettingsWithRawResponse,
)
from .yggdrasil_style import (
    AsyncYggdrasilStyle,
    AsyncYggdrasilStyleWithRawResponse,
    YggdrasilStyle,
    YggdrasilStyleWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        TaskExecutorParam,
    )


class AsyncYggdrasil(ApiBaseAsync):
    """Yggdrasil API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilWithRawResponse(self)

    @functools.cached_property
    def approval_rules(self) -> AsyncYggdrasilApprovalRules:
        """The approval rules API."""
        return AsyncYggdrasilApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def assist(self) -> AsyncYggdrasilAssist:
        """The assist API."""
        return AsyncYggdrasilAssist(self._cfg, self._httpx_client)

    @functools.cached_property
    def builds(self) -> AsyncYggdrasilBuilds:
        """The builds API."""
        return AsyncYggdrasilBuilds(self._cfg, self._httpx_client)

    @functools.cached_property
    def changes(self) -> AsyncYggdrasilChanges:
        """The changes API."""
        return AsyncYggdrasilChanges(self._cfg, self._httpx_client)

    @functools.cached_property
    def drafts(self) -> AsyncYggdrasilDrafts:
        """The drafts API."""
        return AsyncYggdrasilDrafts(self._cfg, self._httpx_client)

    @functools.cached_property
    def nodes(self) -> AsyncYggdrasilNodes:
        """The nodes API."""
        return AsyncYggdrasilNodes(self._cfg, self._httpx_client)

    @functools.cached_property
    def products(self) -> AsyncYggdrasilProducts:
        """The products API."""
        return AsyncYggdrasilProducts(self._cfg, self._httpx_client)

    @functools.cached_property
    def releases(self) -> AsyncYggdrasilReleases:
        """The releases API."""
        return AsyncYggdrasilReleases(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> AsyncYggdrasilRuns:
        """The runs API."""
        return AsyncYggdrasilRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> AsyncYggdrasilSettings:
        """The settings API."""
        return AsyncYggdrasilSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def style(self) -> AsyncYggdrasilStyle:
        """The style API."""
        return AsyncYggdrasilStyle(self._cfg, self._httpx_client)

    async def wake_app(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppWake:
        """One attempt to wake an app of the organization (a Preview's, or Staging's or Production's, which
        may run in another harbor) before it is opened: one request to the address the operator
        reported for it, which wakes a Preview asleep. `awake` once the app answers with something other
        than a 5xx; until then the page asks again, so a person never lands on the `502` a cold start
        may answer. Nothing is written: the request is the one a browser would send. The app is read as
        the caller may read it: one they may not read is `unreadable`, never knocked on."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/apps/{app_id}/wake",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AppWake)

    async def retrieve_home(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Home:
        """The caller's teams, the Tree of the catalog (the harbor of the route) and its settings."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/home",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Home)

    async def retrieve_inbox(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Inbox:
        """What waits on the caller across the products of the catalog (the oldest first), each product's
        next step whoever takes it (the catalog's "Next" column), and the Changes whose state could not
        be read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/inbox",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Inbox)

    async def update_plan_task(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        task_id: UUID,
        *,
        executor: TaskExecutor | TaskExecutorParam | None | Unset = UNSET,
        status: PlanTaskStatus | PlanTaskStatusLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/plan-tasks/{task_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "task_id": encode_path_param("task_id", task_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateTaskRequest(
                        executor=executor,
                        status=status,
                    ),
                    UpdateTaskRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, PlanView)

    async def retrieve_portfolio(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Portfolio:
        """Every app of the catalog: its owner team, the version in use (or what it waits for, and for
        whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
        Production's apps are read with the caller's own container-app rights."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/portfolio",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Portfolio)

    async def retrieve_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductDraftSlot:
        """The caller's newest New product in progress in this catalog, when they have one. Kept for a
        console that still reads the single draft: the journey reads `…/drafts/{draft_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ProductDraftSlot)

    async def update_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        form: dict[str, t.Any],
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SavedProductDraft:
        """Saves over the caller's newest New product in progress, or starts one. Kept for a console that
        still saves the single draft: the journey saves `…/drafts/{draft_id}`.

        :param form: The workshop's state, as the console writes it: a JSON object, at most 256 KiB.
        :param name: What the draft is listed by: the app's name once the Builder found one, else the need as the person wrote it. Empty while there is none."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SaveProductDraftRequest(
                        form=form,
                        name=name,
                    ),
                    SaveProductDraftRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SavedProductDraft)

    async def delete_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Drops the caller's newest New product in progress. Kept for a console that still drops the
        single draft: the journey drops `…/drafts/{draft_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def retrieve_readiness(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SetupReadiness:
        """What this environment still needs before the caller can take an app from a need to a running
        build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
        it (and where): the AI model and whether its provider takes the key (the last check, at most
        a few minutes old: the provider is not asked on every read), the code host, the caller's right
        to create workstations, and a build runner or the right to create one (the Builder's
        preflight). Empty and `ready` when nothing is missing. A read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/readiness",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SetupReadiness)

    async def list_templates(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Template]:
        """The templates a new product can start from, with the parts, database and volume each starts with."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/templates",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Template])


class AsyncYggdrasilWithRawResponse:
    """The methods of :class:`AsyncYggdrasil`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasil) -> None:
        self._resource = resource
        self.wake_app = async_to_raw_response_wrapper(resource.wake_app)
        self.retrieve_home = async_to_raw_response_wrapper(resource.retrieve_home)
        self.retrieve_inbox = async_to_raw_response_wrapper(resource.retrieve_inbox)
        self.update_plan_task = async_to_raw_response_wrapper(resource.update_plan_task)
        self.retrieve_portfolio = async_to_raw_response_wrapper(
            resource.retrieve_portfolio
        )
        self.retrieve_product_draft = async_to_raw_response_wrapper(
            resource.retrieve_product_draft
        )
        self.update_product_draft = async_to_raw_response_wrapper(
            resource.update_product_draft
        )
        self.delete_product_draft = async_to_raw_response_wrapper(
            resource.delete_product_draft
        )
        self.retrieve_readiness = async_to_raw_response_wrapper(
            resource.retrieve_readiness
        )
        self.list_templates = async_to_raw_response_wrapper(resource.list_templates)

    @property
    def approval_rules(self) -> AsyncYggdrasilApprovalRulesWithRawResponse:
        """The approval rules API."""
        return AsyncYggdrasilApprovalRulesWithRawResponse(self._resource.approval_rules)

    @property
    def assist(self) -> AsyncYggdrasilAssistWithRawResponse:
        """The assist API."""
        return AsyncYggdrasilAssistWithRawResponse(self._resource.assist)

    @property
    def builds(self) -> AsyncYggdrasilBuildsWithRawResponse:
        """The builds API."""
        return AsyncYggdrasilBuildsWithRawResponse(self._resource.builds)

    @property
    def changes(self) -> AsyncYggdrasilChangesWithRawResponse:
        """The changes API."""
        return AsyncYggdrasilChangesWithRawResponse(self._resource.changes)

    @property
    def drafts(self) -> AsyncYggdrasilDraftsWithRawResponse:
        """The drafts API."""
        return AsyncYggdrasilDraftsWithRawResponse(self._resource.drafts)

    @property
    def nodes(self) -> AsyncYggdrasilNodesWithRawResponse:
        """The nodes API."""
        return AsyncYggdrasilNodesWithRawResponse(self._resource.nodes)

    @property
    def products(self) -> AsyncYggdrasilProductsWithRawResponse:
        """The products API."""
        return AsyncYggdrasilProductsWithRawResponse(self._resource.products)

    @property
    def releases(self) -> AsyncYggdrasilReleasesWithRawResponse:
        """The releases API."""
        return AsyncYggdrasilReleasesWithRawResponse(self._resource.releases)

    @property
    def runs(self) -> AsyncYggdrasilRunsWithRawResponse:
        """The runs API."""
        return AsyncYggdrasilRunsWithRawResponse(self._resource.runs)

    @property
    def settings(self) -> AsyncYggdrasilSettingsWithRawResponse:
        """The settings API."""
        return AsyncYggdrasilSettingsWithRawResponse(self._resource.settings)

    @property
    def style(self) -> AsyncYggdrasilStyleWithRawResponse:
        """The style API."""
        return AsyncYggdrasilStyleWithRawResponse(self._resource.style)


class Yggdrasil(ApiBaseSync):
    """Yggdrasil API."""

    @property
    def with_raw_response(self) -> YggdrasilWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilWithRawResponse(self)

    @functools.cached_property
    def approval_rules(self) -> YggdrasilApprovalRules:
        """The approval rules API."""
        return YggdrasilApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def assist(self) -> YggdrasilAssist:
        """The assist API."""
        return YggdrasilAssist(self._cfg, self._httpx_client)

    @functools.cached_property
    def builds(self) -> YggdrasilBuilds:
        """The builds API."""
        return YggdrasilBuilds(self._cfg, self._httpx_client)

    @functools.cached_property
    def changes(self) -> YggdrasilChanges:
        """The changes API."""
        return YggdrasilChanges(self._cfg, self._httpx_client)

    @functools.cached_property
    def drafts(self) -> YggdrasilDrafts:
        """The drafts API."""
        return YggdrasilDrafts(self._cfg, self._httpx_client)

    @functools.cached_property
    def nodes(self) -> YggdrasilNodes:
        """The nodes API."""
        return YggdrasilNodes(self._cfg, self._httpx_client)

    @functools.cached_property
    def products(self) -> YggdrasilProducts:
        """The products API."""
        return YggdrasilProducts(self._cfg, self._httpx_client)

    @functools.cached_property
    def releases(self) -> YggdrasilReleases:
        """The releases API."""
        return YggdrasilReleases(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> YggdrasilRuns:
        """The runs API."""
        return YggdrasilRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> YggdrasilSettings:
        """The settings API."""
        return YggdrasilSettings(self._cfg, self._httpx_client)

    @functools.cached_property
    def style(self) -> YggdrasilStyle:
        """The style API."""
        return YggdrasilStyle(self._cfg, self._httpx_client)

    def wake_app(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppWake:
        """One attempt to wake an app of the organization (a Preview's, or Staging's or Production's, which
        may run in another harbor) before it is opened: one request to the address the operator
        reported for it, which wakes a Preview asleep. `awake` once the app answers with something other
        than a 5xx; until then the page asks again, so a person never lands on the `502` a cold start
        may answer. Nothing is written: the request is the one a browser would send. The app is read as
        the caller may read it: one they may not read is `unreadable`, never knocked on."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/apps/{app_id}/wake",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, AppWake)

    def retrieve_home(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Home:
        """The caller's teams, the Tree of the catalog (the harbor of the route) and its settings."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/home",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Home)

    def retrieve_inbox(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Inbox:
        """What waits on the caller across the products of the catalog (the oldest first), each product's
        next step whoever takes it (the catalog's "Next" column), and the Changes whose state could not
        be read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/inbox",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Inbox)

    def update_plan_task(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        task_id: UUID,
        *,
        executor: TaskExecutor | TaskExecutorParam | None | Unset = UNSET,
        status: PlanTaskStatus | PlanTaskStatusLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/plan-tasks/{task_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "task_id": encode_path_param("task_id", task_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateTaskRequest(
                        executor=executor,
                        status=status,
                    ),
                    UpdateTaskRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, PlanView)

    def retrieve_portfolio(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Portfolio:
        """Every app of the catalog: its owner team, the version in use (or what it waits for, and for
        whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
        Production's apps are read with the caller's own container-app rights."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/portfolio",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, Portfolio)

    def retrieve_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductDraftSlot:
        """The caller's newest New product in progress in this catalog, when they have one. Kept for a
        console that still reads the single draft: the journey reads `…/drafts/{draft_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ProductDraftSlot)

    def update_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        form: dict[str, t.Any],
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SavedProductDraft:
        """Saves over the caller's newest New product in progress, or starts one. Kept for a console that
        still saves the single draft: the journey saves `…/drafts/{draft_id}`.

        :param form: The workshop's state, as the console writes it: a JSON object, at most 256 KiB.
        :param name: What the draft is listed by: the app's name once the Builder found one, else the need as the person wrote it. Empty while there is none."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SaveProductDraftRequest(
                        form=form,
                        name=name,
                    ),
                    SaveProductDraftRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SavedProductDraft)

    def delete_product_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Drops the caller's newest New product in progress. Kept for a console that still drops the
        single draft: the journey drops `…/drafts/{draft_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def retrieve_readiness(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SetupReadiness:
        """What this environment still needs before the caller can take an app from a need to a running
        build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
        it (and where): the AI model and whether its provider takes the key (the last check, at most
        a few minutes old: the provider is not asked on every read), the code host, the caller's right
        to create workstations, and a build runner or the right to create one (the Builder's
        preflight). Empty and `ready` when nothing is missing. A read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/readiness",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SetupReadiness)

    def list_templates(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[Template]:
        """The templates a new product can start from, with the parts, database and volume each starts with."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/templates",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[Template])


class YggdrasilWithRawResponse:
    """The methods of :class:`Yggdrasil`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Yggdrasil) -> None:
        self._resource = resource
        self.wake_app = to_raw_response_wrapper(resource.wake_app)
        self.retrieve_home = to_raw_response_wrapper(resource.retrieve_home)
        self.retrieve_inbox = to_raw_response_wrapper(resource.retrieve_inbox)
        self.update_plan_task = to_raw_response_wrapper(resource.update_plan_task)
        self.retrieve_portfolio = to_raw_response_wrapper(resource.retrieve_portfolio)
        self.retrieve_product_draft = to_raw_response_wrapper(
            resource.retrieve_product_draft
        )
        self.update_product_draft = to_raw_response_wrapper(
            resource.update_product_draft
        )
        self.delete_product_draft = to_raw_response_wrapper(
            resource.delete_product_draft
        )
        self.retrieve_readiness = to_raw_response_wrapper(resource.retrieve_readiness)
        self.list_templates = to_raw_response_wrapper(resource.list_templates)

    @property
    def approval_rules(self) -> YggdrasilApprovalRulesWithRawResponse:
        """The approval rules API."""
        return YggdrasilApprovalRulesWithRawResponse(self._resource.approval_rules)

    @property
    def assist(self) -> YggdrasilAssistWithRawResponse:
        """The assist API."""
        return YggdrasilAssistWithRawResponse(self._resource.assist)

    @property
    def builds(self) -> YggdrasilBuildsWithRawResponse:
        """The builds API."""
        return YggdrasilBuildsWithRawResponse(self._resource.builds)

    @property
    def changes(self) -> YggdrasilChangesWithRawResponse:
        """The changes API."""
        return YggdrasilChangesWithRawResponse(self._resource.changes)

    @property
    def drafts(self) -> YggdrasilDraftsWithRawResponse:
        """The drafts API."""
        return YggdrasilDraftsWithRawResponse(self._resource.drafts)

    @property
    def nodes(self) -> YggdrasilNodesWithRawResponse:
        """The nodes API."""
        return YggdrasilNodesWithRawResponse(self._resource.nodes)

    @property
    def products(self) -> YggdrasilProductsWithRawResponse:
        """The products API."""
        return YggdrasilProductsWithRawResponse(self._resource.products)

    @property
    def releases(self) -> YggdrasilReleasesWithRawResponse:
        """The releases API."""
        return YggdrasilReleasesWithRawResponse(self._resource.releases)

    @property
    def runs(self) -> YggdrasilRunsWithRawResponse:
        """The runs API."""
        return YggdrasilRunsWithRawResponse(self._resource.runs)

    @property
    def settings(self) -> YggdrasilSettingsWithRawResponse:
        """The settings API."""
        return YggdrasilSettingsWithRawResponse(self._resource.settings)

    @property
    def style(self) -> YggdrasilStyleWithRawResponse:
        """The style API."""
        return YggdrasilStyleWithRawResponse(self._resource.style)
