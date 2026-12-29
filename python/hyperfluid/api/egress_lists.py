# this file is @generated
"""Egress lists API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateEgressListRequest,
    EgressListDto,
    EgressListImpactResponse,
    EgressRuleDto,
    UpdateEgressListRequest,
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
from .egress_lists_items import (
    AsyncEgressListsItems,
    AsyncEgressListsItemsWithRawResponse,
    EgressListsItems,
    EgressListsItemsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        EgressRuleDtoParam,
    )


class AsyncEgressLists(ApiBaseAsync):
    """Egress lists API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncEgressListsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncEgressListsWithRawResponse(self)

    @functools.cached_property
    def items(self) -> AsyncEgressListsItems:
        """The items API."""
        return AsyncEgressListsItems(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EgressListDto]:
        """The environment's egress lists, each with its items' status and who
        attaches it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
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
        return decode_response(response, list[EgressListDto])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam],
        accept: bool | None | Unset = UNSET,
        created_with_kind: str | None | Unset = UNSET,
        created_with_name: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        inherit: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """Create an egress list. Each item is proposed until the organization's
        list holds it; with `accept: true` a reviewer accepts what the platform
        offers in the same step.

        :param accept: Accept, in the same call, every item the platform offers (needs `organization_egress:review`).
        :param created_with_kind: The kind of the resource the list is created with: the list is deleted with it unless something else attaches it.
        :param inherit: Absent = off.
        :param name: A DNS-1123 label of at most 50 characters; derived from `display_name` when absent."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateEgressListRequest(
                        accept=accept,
                        created_with_kind=created_with_kind,
                        created_with_name=created_with_name,
                        description=description,
                        display_name=display_name,
                        inherit=inherit,
                        name=name,
                        rules=rules,
                    ),
                    CreateEgressListRequest,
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
        return decode_response(response, EgressListDto)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """One egress list."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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
        return decode_response(response, EgressListDto)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam],
        accept: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        inherit: bool | None | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
        longer applies, and it is proposed again.

        :param resource_version: The `resource_version` of the list as read. When given and the list changed since, nothing is written: 409 `concurrent_write`. Absent, the replacement wins."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                },
                json_body=to_json_value(
                    UpdateEgressListRequest(
                        accept=accept,
                        description=description,
                        display_name=display_name,
                        inherit=inherit,
                        resource_version=resource_version,
                        rules=rules,
                    ),
                    UpdateEgressListRequest,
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
        return decode_response(response, EgressListDto)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a list nothing attaches."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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

    async def retrieve_impact(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListImpactResponse:
        """What saving the list touches: every resource that attaches it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/impact",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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
        return decode_response(response, EgressListImpactResponse)


class AsyncEgressListsWithRawResponse:
    """The methods of :class:`AsyncEgressLists`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncEgressLists) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.retrieve_impact = async_to_raw_response_wrapper(resource.retrieve_impact)

    @property
    def items(self) -> AsyncEgressListsItemsWithRawResponse:
        """The items API."""
        return AsyncEgressListsItemsWithRawResponse(self._resource.items)


class EgressLists(ApiBaseSync):
    """Egress lists API."""

    @property
    def with_raw_response(self) -> EgressListsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return EgressListsWithRawResponse(self)

    @functools.cached_property
    def items(self) -> EgressListsItems:
        """The items API."""
        return EgressListsItems(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EgressListDto]:
        """The environment's egress lists, each with its items' status and who
        attaches it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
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
        return decode_response(response, list[EgressListDto])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam],
        accept: bool | None | Unset = UNSET,
        created_with_kind: str | None | Unset = UNSET,
        created_with_name: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        inherit: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """Create an egress list. Each item is proposed until the organization's
        list holds it; with `accept: true` a reviewer accepts what the platform
        offers in the same step.

        :param accept: Accept, in the same call, every item the platform offers (needs `organization_egress:review`).
        :param created_with_kind: The kind of the resource the list is created with: the list is deleted with it unless something else attaches it.
        :param inherit: Absent = off.
        :param name: A DNS-1123 label of at most 50 characters; derived from `display_name` when absent."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateEgressListRequest(
                        accept=accept,
                        created_with_kind=created_with_kind,
                        created_with_name=created_with_name,
                        description=description,
                        display_name=display_name,
                        inherit=inherit,
                        name=name,
                        rules=rules,
                    ),
                    CreateEgressListRequest,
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
        return decode_response(response, EgressListDto)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """One egress list."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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
        return decode_response(response, EgressListDto)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam],
        accept: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        inherit: bool | None | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListDto:
        """Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
        longer applies, and it is proposed again.

        :param resource_version: The `resource_version` of the list as read. When given and the list changed since, nothing is written: 409 `concurrent_write`. Absent, the replacement wins."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                },
                json_body=to_json_value(
                    UpdateEgressListRequest(
                        accept=accept,
                        description=description,
                        display_name=display_name,
                        inherit=inherit,
                        resource_version=resource_version,
                        rules=rules,
                    ),
                    UpdateEgressListRequest,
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
        return decode_response(response, EgressListDto)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a list nothing attaches."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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

    def retrieve_impact(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressListImpactResponse:
        """What saving the list touches: every resource that attaches it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/impact",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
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
        return decode_response(response, EgressListImpactResponse)


class EgressListsWithRawResponse:
    """The methods of :class:`EgressLists`, returning an :class:`APIResponse`."""

    def __init__(self, resource: EgressLists) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.retrieve_impact = to_raw_response_wrapper(resource.retrieve_impact)

    @property
    def items(self) -> EgressListsItemsWithRawResponse:
        """The items API."""
        return EgressListsItemsWithRawResponse(self._resource.items)
