# this file is @generated
"""Yggdrasil products API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AllowBuilderEgressRequest,
    Architecture,
    BuilderEgressView,
    ChangeKind,
    ChangeKindLiteral,
    ChangeView,
    CreateChangeRequest,
    DescribeArea,
    DescribeAreaLiteral,
    DescribeRequest,
    DescribeStarted,
    EnvironmentView,
    ForgeAccess,
    ForgeAccessRequest,
    ItemEdit,
    NextVersion,
    PreviewEntry,
    ProductActivity,
    ProductPeople,
    ProductView,
    ResourceKindsView,
    SetBuilderEgressRequest,
    SetDraftRequest,
    SpecEditRequest,
    SpecEditResult,
    SpecView,
    StartFrom,
    StartFromLiteral,
    UpdateProductRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)
from .yggdrasil_products_code import (
    AsyncYggdrasilProductsCode,
    AsyncYggdrasilProductsCodeWithRawResponse,
    YggdrasilProductsCode,
    YggdrasilProductsCodeWithRawResponse,
)
from .yggdrasil_products_design import (
    AsyncYggdrasilProductsDesign,
    AsyncYggdrasilProductsDesignWithRawResponse,
    YggdrasilProductsDesign,
    YggdrasilProductsDesignWithRawResponse,
)
from .yggdrasil_products_environments import (
    AsyncYggdrasilProductsEnvironments,
    AsyncYggdrasilProductsEnvironmentsWithRawResponse,
    YggdrasilProductsEnvironments,
    YggdrasilProductsEnvironmentsWithRawResponse,
)
from .yggdrasil_products_releases import (
    AsyncYggdrasilProductsReleases,
    AsyncYggdrasilProductsReleasesWithRawResponse,
    YggdrasilProductsReleases,
    YggdrasilProductsReleasesWithRawResponse,
)
from .yggdrasil_products_style import (
    AsyncYggdrasilProductsStyle,
    AsyncYggdrasilProductsStyleWithRawResponse,
    YggdrasilProductsStyle,
    YggdrasilProductsStyleWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        ItemEditParam,
    )


class AsyncYggdrasilProducts(ApiBaseAsync):
    """Yggdrasil products API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilProductsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilProductsWithRawResponse(self)

    @functools.cached_property
    def code(self) -> AsyncYggdrasilProductsCode:
        """The code API."""
        return AsyncYggdrasilProductsCode(self._cfg, self._httpx_client)

    @functools.cached_property
    def design(self) -> AsyncYggdrasilProductsDesign:
        """The design API."""
        return AsyncYggdrasilProductsDesign(self._cfg, self._httpx_client)

    @functools.cached_property
    def environments(self) -> AsyncYggdrasilProductsEnvironments:
        """The environments API."""
        return AsyncYggdrasilProductsEnvironments(self._cfg, self._httpx_client)

    @functools.cached_property
    def releases(self) -> AsyncYggdrasilProductsReleases:
        """The releases API."""
        return AsyncYggdrasilProductsReleases(self._cfg, self._httpx_client)

    @functools.cached_property
    def style(self) -> AsyncYggdrasilProductsStyle:
        """The style API."""
        return AsyncYggdrasilProductsStyle(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """A product with its owner, Changes and releases."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductView)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a product and its history; refused while an environment has an app or a Change is open.
        Its repository is archived, never deleted."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        clear_steward: bool | None = None,
        name: str | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        production_harbor_id: UUID | None | Unset = UNSET,
        staging_harbor_id: UUID | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """Rename a product, change its owner or steward team (the current team must
        consent and be a member, a holder of `GroupUpdate` repairs a lost one), or
        name its Preview and Production harbor, which must be the catalog's own.

        :param production_harbor_id: Production's harbor, under the same rule.
        :param staging_harbor_id: Preview's harbor: only the catalog's own, the one every environment is in. Any other is refused with 409 `harbor_not_in_catalog` (ADR-0060 D12)."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateProductRequest(
                        clear_steward=clear_steward,
                        name=name,
                        owner_group_id=owner_group_id,
                        production_harbor_id=production_harbor_id,
                        staging_harbor_id=staging_harbor_id,
                        steward_group_id=steward_group_id,
                    ),
                    UpdateProductRequest,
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
        return decode_response(response, ProductView)

    async def retrieve_architecture(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        change: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Architecture:
        """What the product is made of and where it runs: its parts, databases, volumes and links, each with
        the file and line it is read from, at a recorded version of `main` (the head by default) or for
        a Change (before and after); the deployments that run it now; and the Guardrails of the Plan
        that made it.

        :param version: A recorded version of `main`; the head by default.
        :param change: A Change: its architecture once applied, beside the one it started from."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/architecture",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "change": change,
                    },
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
        return decode_response(response, Architecture)

    async def retrieve_builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
        model and the hosts its template declares), whether the caller may allow one, and the team that
        decides: the steward team, else the owner team."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, BuilderEgressView)

    async def update_builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        fqdns: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
        profile when the next run starts, one added reaches it at once. Only the steward team, else the
        owner team, may."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetBuilderEgressRequest(
                        fqdns=fqdns,
                    ),
                    SetBuilderEgressRequest,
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
        return decode_response(response, BuilderEgressView)

    async def builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        fqdn: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """Allow a host a Builder ran into for every Builder session of the product: kept with the
        product (every teammate's run gets it too) and added at once to the product's Builder profile,
        so a run blocked on it goes on without a restart. Only the steward team, else the owner team,
        may.

        :param fqdn: A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AllowBuilderEgressRequest(
                        fqdn=fqdn,
                    ),
                    AllowBuilderEgressRequest,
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
        return decode_response(response, BuilderEgressView)

    async def create_change(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        start_from: StartFrom | StartFromLiteral,
        title: str,
        why: str,
        kind: ChangeKind | ChangeKindLiteral | None | Unset = UNSET,
        sentence: str | None | Unset = UNSET,
        slug: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant, the
        Spec it wrote from a sentence, in one commit by the caller.

        :param sentence: What the expert wants, in their words; required by `assist`.
        :param slug: The folder of the Change under `openspec/changes/`; made from the title when absent."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/changes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateChangeRequest(
                        kind=kind,
                        sentence=sentence,
                        slug=slug,
                        start_from=start_from,
                        title=title,
                        why=why,
                    ),
                    CreateChangeRequest,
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
        return decode_response(response, ChangeView)

    async def create_check(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Run the Example checks of the release Staging runs. The console calls the
        app over HTTP, step by step, and stores what it answers on Staging: only
        these results make an Example Checked or Failing. The owner or the technical
        team runs them, once a minute per product, while Staging runs the release
        and is Ready."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/checks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, EnvironmentView)

    async def describe(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        area: DescribeArea | DescribeAreaLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeStarted:
        """Describe what's built: opens a draft Change of kind `describe` ("Describe what's built", by the
        caller) with the proposals the files make (Parts, Entities, Decisions, Roles), asks a crawl of
        `main`'s Build, and starts the Assistant. While one is open, 409 `describe_in_progress: <id>`
        names it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/describe",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DescribeRequest(
                        area=area,
                    ),
                    DescribeRequest,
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
        return decode_response(response, DescribeStarted)

    async def update_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        change_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """Make another live Change the caller's current draft on this product."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetDraftRequest(
                        change_id=change_id,
                    ),
                    SetDraftRequest,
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
        return decode_response(response, ProductView)

    async def create_edit(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        edits: t.Sequence[ItemEdit | ItemEditParam],
        change_id: UUID | None | Unset = UNSET,
        new_change: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpecEditResult:
        """Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
        current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
        Resource rewrites the draft's `yggdrasil/resources.yaml` (its `infra` layer), admitted against
        the resource kind registry and what the organization offers.

        :param change_id: The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the first edit.
        :param new_change: Start a new draft for these edits ("New change")."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/edits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SpecEditRequest(
                        change_id=change_id,
                        edits=edits,
                        new_change=new_change,
                    ),
                    SpecEditRequest,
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
        return decode_response(response, SpecEditResult)

    async def list_events(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductActivity:
        """What happened to a product, newest first: every step of its Changes, and each release's life
        (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
        when, and the Change, release and environment it is about."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductActivity)

    async def forge_access(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        change_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgeAccess:
        """Open the product in the forge: the caller, a person of the product's owner or steward team, is
        put in the repository's forge write team (Change branches and comments; `main` and the tags stay
        the console's), and gets the page to open: the repository, or the request to merge of the
        Change `change_id` (its branch while it has none). Nobody else's access changes.

        :param change_id: A Change of the product: its request to merge, or its branch while it has none. The repository when absent."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/forge-access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ForgeAccessRequest(
                        change_id=change_id,
                    ),
                    ForgeAccessRequest,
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
        return decode_response(response, ForgeAccess)

    async def list_next_versions(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NextVersion]:
        """The later versions a product keeps beside it since it was built from its first one ("Choose a
        first version"), by number: what the app's page offers to build next. A read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/next-versions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[NextVersion])

    async def export_openspec(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """The product's `openspec/` folder at a recorded Spec version, archive included, as a zip.

        :param version: A recorded version of `main`; the head by default."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/openspec",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                    },
                ),
                binary=True,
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
        return AsyncBinaryResponse(response)

    async def retrieve_people(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductPeople:
        """The people of a product: the members of its owner and technical teams, one row per person
        with every role they hold."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/people",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductPeople)

    async def list_previews(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PreviewEntry]:
        """The Previews of the product's draft and open Changes, the newest Change first: running, asleep
        (since when), stopped (by whom, when), and whether the caller may stop or start each. One
        query; nothing is asked of Kubernetes."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/previews",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[PreviewEntry])

    async def list_resource_kinds(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceKindsView:
        """The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each with
        whether the organization offers it now, the feature it needs, what its `config` reads and what
        removing one does; the models the organization's AI gateway offers the product."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/resource-kinds",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ResourceKindsView)

    async def retrieve_spec(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        change_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpecView:
        """The Spec at a recorded version of `main`, or at the head of an open Change's branch, read from the
        repository: its items, parts, Interfaces, edges, resources and files, and what is wrong in them.

        :param version: A recorded version of `main`; the head by default.
        :param change_id: The open Change whose branch to read instead of `main`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/spec",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "change_id": change_id,
                    },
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
        return decode_response(response, SpecView)


class AsyncYggdrasilProductsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilProducts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilProducts) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_architecture = async_to_raw_response_wrapper(
            resource.retrieve_architecture
        )
        self.retrieve_builder_egress = async_to_raw_response_wrapper(
            resource.retrieve_builder_egress
        )
        self.update_builder_egress = async_to_raw_response_wrapper(
            resource.update_builder_egress
        )
        self.builder_egress = async_to_raw_response_wrapper(resource.builder_egress)
        self.create_change = async_to_raw_response_wrapper(resource.create_change)
        self.create_check = async_to_raw_response_wrapper(resource.create_check)
        self.describe = async_to_raw_response_wrapper(resource.describe)
        self.update_draft = async_to_raw_response_wrapper(resource.update_draft)
        self.create_edit = async_to_raw_response_wrapper(resource.create_edit)
        self.list_events = async_to_raw_response_wrapper(resource.list_events)
        self.forge_access = async_to_raw_response_wrapper(resource.forge_access)
        self.list_next_versions = async_to_raw_response_wrapper(
            resource.list_next_versions
        )
        self.export_openspec = async_to_raw_response_wrapper(resource.export_openspec)
        self.retrieve_people = async_to_raw_response_wrapper(resource.retrieve_people)
        self.list_previews = async_to_raw_response_wrapper(resource.list_previews)
        self.list_resource_kinds = async_to_raw_response_wrapper(
            resource.list_resource_kinds
        )
        self.retrieve_spec = async_to_raw_response_wrapper(resource.retrieve_spec)

    @property
    def code(self) -> AsyncYggdrasilProductsCodeWithRawResponse:
        """The code API."""
        return AsyncYggdrasilProductsCodeWithRawResponse(self._resource.code)

    @property
    def design(self) -> AsyncYggdrasilProductsDesignWithRawResponse:
        """The design API."""
        return AsyncYggdrasilProductsDesignWithRawResponse(self._resource.design)

    @property
    def environments(self) -> AsyncYggdrasilProductsEnvironmentsWithRawResponse:
        """The environments API."""
        return AsyncYggdrasilProductsEnvironmentsWithRawResponse(
            self._resource.environments
        )

    @property
    def releases(self) -> AsyncYggdrasilProductsReleasesWithRawResponse:
        """The releases API."""
        return AsyncYggdrasilProductsReleasesWithRawResponse(self._resource.releases)

    @property
    def style(self) -> AsyncYggdrasilProductsStyleWithRawResponse:
        """The style API."""
        return AsyncYggdrasilProductsStyleWithRawResponse(self._resource.style)


class YggdrasilProducts(ApiBaseSync):
    """Yggdrasil products API."""

    @property
    def with_raw_response(self) -> YggdrasilProductsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilProductsWithRawResponse(self)

    @functools.cached_property
    def code(self) -> YggdrasilProductsCode:
        """The code API."""
        return YggdrasilProductsCode(self._cfg, self._httpx_client)

    @functools.cached_property
    def design(self) -> YggdrasilProductsDesign:
        """The design API."""
        return YggdrasilProductsDesign(self._cfg, self._httpx_client)

    @functools.cached_property
    def environments(self) -> YggdrasilProductsEnvironments:
        """The environments API."""
        return YggdrasilProductsEnvironments(self._cfg, self._httpx_client)

    @functools.cached_property
    def releases(self) -> YggdrasilProductsReleases:
        """The releases API."""
        return YggdrasilProductsReleases(self._cfg, self._httpx_client)

    @functools.cached_property
    def style(self) -> YggdrasilProductsStyle:
        """The style API."""
        return YggdrasilProductsStyle(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """A product with its owner, Changes and releases."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductView)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a product and its history; refused while an environment has an app or a Change is open.
        Its repository is archived, never deleted."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        clear_steward: bool | None = None,
        name: str | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        production_harbor_id: UUID | None | Unset = UNSET,
        staging_harbor_id: UUID | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """Rename a product, change its owner or steward team (the current team must
        consent and be a member, a holder of `GroupUpdate` repairs a lost one), or
        name its Preview and Production harbor, which must be the catalog's own.

        :param production_harbor_id: Production's harbor, under the same rule.
        :param staging_harbor_id: Preview's harbor: only the catalog's own, the one every environment is in. Any other is refused with 409 `harbor_not_in_catalog` (ADR-0060 D12)."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateProductRequest(
                        clear_steward=clear_steward,
                        name=name,
                        owner_group_id=owner_group_id,
                        production_harbor_id=production_harbor_id,
                        staging_harbor_id=staging_harbor_id,
                        steward_group_id=steward_group_id,
                    ),
                    UpdateProductRequest,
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
        return decode_response(response, ProductView)

    def retrieve_architecture(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        change: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Architecture:
        """What the product is made of and where it runs: its parts, databases, volumes and links, each with
        the file and line it is read from, at a recorded version of `main` (the head by default) or for
        a Change (before and after); the deployments that run it now; and the Guardrails of the Plan
        that made it.

        :param version: A recorded version of `main`; the head by default.
        :param change: A Change: its architecture once applied, beside the one it started from."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/architecture",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "change": change,
                    },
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
        return decode_response(response, Architecture)

    def retrieve_builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
        model and the hosts its template declares), whether the caller may allow one, and the team that
        decides: the steward team, else the owner team."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, BuilderEgressView)

    def update_builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        fqdns: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
        profile when the next run starts, one added reaches it at once. Only the steward team, else the
        owner team, may."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetBuilderEgressRequest(
                        fqdns=fqdns,
                    ),
                    SetBuilderEgressRequest,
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
        return decode_response(response, BuilderEgressView)

    def builder_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        fqdn: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuilderEgressView:
        """Allow a host a Builder ran into for every Builder session of the product: kept with the
        product (every teammate's run gets it too) and added at once to the product's Builder profile,
        so a run blocked on it goes on without a restart. Only the steward team, else the owner team,
        may.

        :param fqdn: A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AllowBuilderEgressRequest(
                        fqdn=fqdn,
                    ),
                    AllowBuilderEgressRequest,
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
        return decode_response(response, BuilderEgressView)

    def create_change(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        start_from: StartFrom | StartFromLiteral,
        title: str,
        why: str,
        kind: ChangeKind | ChangeKindLiteral | None | Unset = UNSET,
        sentence: str | None | Unset = UNSET,
        slug: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant, the
        Spec it wrote from a sentence, in one commit by the caller.

        :param sentence: What the expert wants, in their words; required by `assist`.
        :param slug: The folder of the Change under `openspec/changes/`; made from the title when absent."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/changes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateChangeRequest(
                        kind=kind,
                        sentence=sentence,
                        slug=slug,
                        start_from=start_from,
                        title=title,
                        why=why,
                    ),
                    CreateChangeRequest,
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
        return decode_response(response, ChangeView)

    def create_check(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Run the Example checks of the release Staging runs. The console calls the
        app over HTTP, step by step, and stores what it answers on Staging: only
        these results make an Example Checked or Failing. The owner or the technical
        team runs them, once a minute per product, while Staging runs the release
        and is Ready."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/checks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, EnvironmentView)

    def describe(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        area: DescribeArea | DescribeAreaLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeStarted:
        """Describe what's built: opens a draft Change of kind `describe` ("Describe what's built", by the
        caller) with the proposals the files make (Parts, Entities, Decisions, Roles), asks a crawl of
        `main`'s Build, and starts the Assistant. While one is open, 409 `describe_in_progress: <id>`
        names it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/describe",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DescribeRequest(
                        area=area,
                    ),
                    DescribeRequest,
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
        return decode_response(response, DescribeStarted)

    def update_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        change_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductView:
        """Make another live Change the caller's current draft on this product."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/draft",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetDraftRequest(
                        change_id=change_id,
                    ),
                    SetDraftRequest,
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
        return decode_response(response, ProductView)

    def create_edit(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        edits: t.Sequence[ItemEdit | ItemEditParam],
        change_id: UUID | None | Unset = UNSET,
        new_change: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpecEditResult:
        """Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
        current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
        Resource rewrites the draft's `yggdrasil/resources.yaml` (its `infra` layer), admitted against
        the resource kind registry and what the organization offers.

        :param change_id: The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the first edit.
        :param new_change: Start a new draft for these edits ("New change")."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/edits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SpecEditRequest(
                        change_id=change_id,
                        edits=edits,
                        new_change=new_change,
                    ),
                    SpecEditRequest,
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
        return decode_response(response, SpecEditResult)

    def list_events(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductActivity:
        """What happened to a product, newest first: every step of its Changes, and each release's life
        (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
        when, and the Change, release and environment it is about."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductActivity)

    def forge_access(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        change_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgeAccess:
        """Open the product in the forge: the caller, a person of the product's owner or steward team, is
        put in the repository's forge write team (Change branches and comments; `main` and the tags stay
        the console's), and gets the page to open: the repository, or the request to merge of the
        Change `change_id` (its branch while it has none). Nobody else's access changes.

        :param change_id: A Change of the product: its request to merge, or its branch while it has none. The repository when absent."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/forge-access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ForgeAccessRequest(
                        change_id=change_id,
                    ),
                    ForgeAccessRequest,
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
        return decode_response(response, ForgeAccess)

    def list_next_versions(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NextVersion]:
        """The later versions a product keeps beside it since it was built from its first one ("Choose a
        first version"), by number: what the app's page offers to build next. A read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/next-versions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[NextVersion])

    def export_openspec(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """The product's `openspec/` folder at a recorded Spec version, archive included, as a zip.

        :param version: A recorded version of `main`; the head by default."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/openspec",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                    },
                ),
                binary=True,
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
        return BinaryResponse(response)

    def retrieve_people(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductPeople:
        """The people of a product: the members of its owner and technical teams, one row per person
        with every role they hold."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/people",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductPeople)

    def list_previews(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PreviewEntry]:
        """The Previews of the product's draft and open Changes, the newest Change first: running, asleep
        (since when), stopped (by whom, when), and whether the caller may stop or start each. One
        query; nothing is asked of Kubernetes."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/previews",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[PreviewEntry])

    def list_resource_kinds(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceKindsView:
        """The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each with
        whether the organization offers it now, the feature it needs, what its `config` reads and what
        removing one does; the models the organization's AI gateway offers the product."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/resource-kinds",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ResourceKindsView)

    def retrieve_spec(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        change_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpecView:
        """The Spec at a recorded version of `main`, or at the head of an open Change's branch, read from the
        repository: its items, parts, Interfaces, edges, resources and files, and what is wrong in them.

        :param version: A recorded version of `main`; the head by default.
        :param change_id: The open Change whose branch to read instead of `main`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/spec",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "change_id": change_id,
                    },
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
        return decode_response(response, SpecView)


class YggdrasilProductsWithRawResponse:
    """The methods of :class:`YggdrasilProducts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilProducts) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_architecture = to_raw_response_wrapper(
            resource.retrieve_architecture
        )
        self.retrieve_builder_egress = to_raw_response_wrapper(
            resource.retrieve_builder_egress
        )
        self.update_builder_egress = to_raw_response_wrapper(
            resource.update_builder_egress
        )
        self.builder_egress = to_raw_response_wrapper(resource.builder_egress)
        self.create_change = to_raw_response_wrapper(resource.create_change)
        self.create_check = to_raw_response_wrapper(resource.create_check)
        self.describe = to_raw_response_wrapper(resource.describe)
        self.update_draft = to_raw_response_wrapper(resource.update_draft)
        self.create_edit = to_raw_response_wrapper(resource.create_edit)
        self.list_events = to_raw_response_wrapper(resource.list_events)
        self.forge_access = to_raw_response_wrapper(resource.forge_access)
        self.list_next_versions = to_raw_response_wrapper(resource.list_next_versions)
        self.export_openspec = to_raw_response_wrapper(resource.export_openspec)
        self.retrieve_people = to_raw_response_wrapper(resource.retrieve_people)
        self.list_previews = to_raw_response_wrapper(resource.list_previews)
        self.list_resource_kinds = to_raw_response_wrapper(resource.list_resource_kinds)
        self.retrieve_spec = to_raw_response_wrapper(resource.retrieve_spec)

    @property
    def code(self) -> YggdrasilProductsCodeWithRawResponse:
        """The code API."""
        return YggdrasilProductsCodeWithRawResponse(self._resource.code)

    @property
    def design(self) -> YggdrasilProductsDesignWithRawResponse:
        """The design API."""
        return YggdrasilProductsDesignWithRawResponse(self._resource.design)

    @property
    def environments(self) -> YggdrasilProductsEnvironmentsWithRawResponse:
        """The environments API."""
        return YggdrasilProductsEnvironmentsWithRawResponse(self._resource.environments)

    @property
    def releases(self) -> YggdrasilProductsReleasesWithRawResponse:
        """The releases API."""
        return YggdrasilProductsReleasesWithRawResponse(self._resource.releases)

    @property
    def style(self) -> YggdrasilProductsStyleWithRawResponse:
        """The style API."""
        return YggdrasilProductsStyleWithRawResponse(self._resource.style)
