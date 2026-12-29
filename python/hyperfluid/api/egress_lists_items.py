# this file is @generated
"""Egress lists items API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AddEgressItemRequest,
    EgressItemDto,
    EgressRuleDto,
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

if t.TYPE_CHECKING:
    from ..models import (
        EgressRuleDtoParam,
    )


class AsyncEgressListsItems(ApiBaseAsync):
    """Egress lists items API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncEgressListsItemsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncEgressListsItemsWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        rule: EgressRuleDto | EgressRuleDtoParam,
        accept: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Add one item to a list ("Add to a list" from a dropped flow): one
        destination with exactly one port entry. Another port of a destination
        already in the list is another item; an item the list holds is left as is."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items",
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
                    AddEgressItemRequest(
                        accept=accept,
                        rule=rule,
                    ),
                    AddEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove one destination from a list."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items/{item_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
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


class AsyncEgressListsItemsWithRawResponse:
    """The methods of :class:`AsyncEgressListsItems`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncEgressListsItems) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class EgressListsItems(ApiBaseSync):
    """Egress lists items API."""

    @property
    def with_raw_response(self) -> EgressListsItemsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return EgressListsItemsWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        *,
        rule: EgressRuleDto | EgressRuleDtoParam,
        accept: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Add one item to a list ("Add to a list" from a dropped flow): one
        destination with exactly one port entry. Another port of a destination
        already in the list is another item; an item the list holds is left as is."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items",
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
                    AddEgressItemRequest(
                        accept=accept,
                        rule=rule,
                    ),
                    AddEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove one destination from a list."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items/{item_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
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


class EgressListsItemsWithRawResponse:
    """The methods of :class:`EgressListsItems`, returning an :class:`APIResponse`."""

    def __init__(self, resource: EgressListsItems) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
