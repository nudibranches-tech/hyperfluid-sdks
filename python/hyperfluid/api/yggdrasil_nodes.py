# this file is @generated
"""Yggdrasil nodes API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateNodeRequest,
    CreateStreamRequest,
    NewOwnerTeam,
    Node,
    NodeKind,
    NodeKindLiteral,
    NodeSeed,
    ProgressEvent,
    SeedFrom,
    SeedFromLiteral,
    UpdateNodeRequest,
    YggNodeView,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncStream,
    Stream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)

if t.TYPE_CHECKING:
    from ..models import (
        CreateNodeRequestParam,
        NewOwnerTeamParam,
        NodeSeedParam,
    )


class AsyncYggdrasilNodes(ApiBaseAsync):
    """Yggdrasil nodes API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilNodesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilNodesWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        kind: NodeKind | NodeKindLiteral,
        name: str,
        slug: str,
        new_owner_team: NewOwnerTeam | NewOwnerTeamParam | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        seed: NodeSeed | NodeSeedParam | None | Unset = UNSET,
        start_from: SeedFrom | SeedFromLiteral | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Node:
        """Create a group or a product owned by one of the caller's teams, or by a team created with
        it (`new_owner_team`, the caller its first member), at the root or in a group that the
        caller's team owns. A product gets its repository, with
        the Spec it starts from (empty, the built-in example, or the Assistant's answer
        to a sentence) as the first commit. A part is declared in the repository and
        cannot be created here. A product records its template (the one a drafted Spec is put on).

        :param owner_group_id: The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`.
        :param parent_id: The group to put it in; absent for the root.
        :param steward_group_id: A product's steward; a group has none."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNodeRequest(
                        kind=kind,
                        name=name,
                        new_owner_team=new_owner_team,
                        owner_group_id=owner_group_id,
                        parent_id=parent_id,
                        seed=seed,
                        slug=slug,
                        start_from=start_from,
                        steward_group_id=steward_group_id,
                    ),
                    CreateNodeRequest,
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
        return decode_response(response, Node)

    async def stream(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        node: CreateNodeRequest | CreateNodeRequestParam,
        build: bool | None = None,
        draft_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncStream[ProgressEvent]:
        """Create a group or a product as `POST .../nodes` does, step by step: `steps`, then a `step` as
        each begins (checking, the team, the repository, its starting files, version 1), `created` with
        the node, and, with `build`, the steps of starting the Builder on version 1 and `started`;
        `done` at the end, or `failed` with the refusal of the step under way. A product whose Builder
        could not start is kept: `created` came first, and the build is asked again on its own.

        :param build: Then start the Builder on version 1 (a product made from a drafted Spec), as `POST .../changes/{change_id}/build` would.
        :param draft_id: The caller's saved New product the app is made from: once the app exists, the draft is marked as used for it (kept, its pages sending on to the app's)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/stream",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateStreamRequest(
                        build=build,
                        draft_id=draft_id,
                        node=node,
                    ),
                    CreateStreamRequest,
                ),
                stream=True,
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
        return AsyncStream(response, ProgressEvent)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        node_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggNodeView:
        """A node with its owner, where it sits and what is in it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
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
        return decode_response(response, YggNodeView)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        node_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a group with nothing in it, or a product with no app and no open Change.
        A product's repository is archived, never deleted."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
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
        node_id: UUID,
        *,
        clear_steward: bool | None = None,
        name: str | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        to_root: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggNodeView:
        """Rename a node, move it, or change its owner or steward team (the current team
        must consent and be a member, a holder of `GroupUpdate` repairs a lost one).

        :param parent_id: Moves a group or a product under this group.
        :param to_root: Moves a group or a product to the root."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateNodeRequest(
                        clear_steward=clear_steward,
                        name=name,
                        owner_group_id=owner_group_id,
                        parent_id=parent_id,
                        steward_group_id=steward_group_id,
                        to_root=to_root,
                    ),
                    UpdateNodeRequest,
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
        return decode_response(response, YggNodeView)


class AsyncYggdrasilNodesWithRawResponse:
    """The methods of :class:`AsyncYggdrasilNodes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilNodes) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.stream = async_to_raw_response_wrapper(resource.stream)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class YggdrasilNodes(ApiBaseSync):
    """Yggdrasil nodes API."""

    @property
    def with_raw_response(self) -> YggdrasilNodesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilNodesWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        kind: NodeKind | NodeKindLiteral,
        name: str,
        slug: str,
        new_owner_team: NewOwnerTeam | NewOwnerTeamParam | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        seed: NodeSeed | NodeSeedParam | None | Unset = UNSET,
        start_from: SeedFrom | SeedFromLiteral | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Node:
        """Create a group or a product owned by one of the caller's teams, or by a team created with
        it (`new_owner_team`, the caller its first member), at the root or in a group that the
        caller's team owns. A product gets its repository, with
        the Spec it starts from (empty, the built-in example, or the Assistant's answer
        to a sentence) as the first commit. A part is declared in the repository and
        cannot be created here. A product records its template (the one a drafted Spec is put on).

        :param owner_group_id: The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`.
        :param parent_id: The group to put it in; absent for the root.
        :param steward_group_id: A product's steward; a group has none."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNodeRequest(
                        kind=kind,
                        name=name,
                        new_owner_team=new_owner_team,
                        owner_group_id=owner_group_id,
                        parent_id=parent_id,
                        seed=seed,
                        slug=slug,
                        start_from=start_from,
                        steward_group_id=steward_group_id,
                    ),
                    CreateNodeRequest,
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
        return decode_response(response, Node)

    def stream(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        node: CreateNodeRequest | CreateNodeRequestParam,
        build: bool | None = None,
        draft_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Stream[ProgressEvent]:
        """Create a group or a product as `POST .../nodes` does, step by step: `steps`, then a `step` as
        each begins (checking, the team, the repository, its starting files, version 1), `created` with
        the node, and, with `build`, the steps of starting the Builder on version 1 and `started`;
        `done` at the end, or `failed` with the refusal of the step under way. A product whose Builder
        could not start is kept: `created` came first, and the build is asked again on its own.

        :param build: Then start the Builder on version 1 (a product made from a drafted Spec), as `POST .../changes/{change_id}/build` would.
        :param draft_id: The caller's saved New product the app is made from: once the app exists, the draft is marked as used for it (kept, its pages sending on to the app's)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/stream",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateStreamRequest(
                        build=build,
                        draft_id=draft_id,
                        node=node,
                    ),
                    CreateStreamRequest,
                ),
                stream=True,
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
        return Stream(response, ProgressEvent)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        node_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggNodeView:
        """A node with its owner, where it sits and what is in it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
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
        return decode_response(response, YggNodeView)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        node_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a group with nothing in it, or a product with no app and no open Change.
        A product's repository is archived, never deleted."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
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
        node_id: UUID,
        *,
        clear_steward: bool | None = None,
        name: str | None | Unset = UNSET,
        owner_group_id: UUID | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        steward_group_id: UUID | None | Unset = UNSET,
        to_root: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggNodeView:
        """Rename a node, move it, or change its owner or steward team (the current team
        must consent and be a member, a holder of `GroupUpdate` repairs a lost one).

        :param parent_id: Moves a group or a product under this group.
        :param to_root: Moves a group or a product to the root."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "node_id": encode_path_param("node_id", node_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateNodeRequest(
                        clear_steward=clear_steward,
                        name=name,
                        owner_group_id=owner_group_id,
                        parent_id=parent_id,
                        steward_group_id=steward_group_id,
                        to_root=to_root,
                    ),
                    UpdateNodeRequest,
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
        return decode_response(response, YggNodeView)


class YggdrasilNodesWithRawResponse:
    """The methods of :class:`YggdrasilNodes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilNodes) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.stream = to_raw_response_wrapper(resource.stream)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
