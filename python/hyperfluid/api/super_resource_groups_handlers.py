# this file is @generated
"""Super resource groups handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataDockResourceGroupsResponse,
    TrinoResourceGroups,
    UpdateDataDockResourceGroupsRequestBody,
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
        TrinoResourceGroupsParam,
    )


class AsyncSuperResourceGroupsHandlers(ApiBaseAsync):
    """Super resource groups handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperResourceGroupsHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperResourceGroupsHandlersWithRawResponse(self)

    async def list_data_dock_resource_groups(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockResourceGroupsResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/resource-groups`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/resource-groups",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, DataDockResourceGroupsResponse)

    async def update_data_dock_resource_groups(
        self,
        data_dock_id: UUID,
        *,
        resource_groups: TrinoResourceGroups
        | TrinoResourceGroupsParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/resource-groups`."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/resource-groups",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockResourceGroupsRequestBody(
                        resource_groups=resource_groups,
                    ),
                    UpdateDataDockResourceGroupsRequestBody,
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


class AsyncSuperResourceGroupsHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperResourceGroupsHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperResourceGroupsHandlers) -> None:
        self.list_data_dock_resource_groups = async_to_raw_response_wrapper(
            resource.list_data_dock_resource_groups
        )
        self.update_data_dock_resource_groups = async_to_raw_response_wrapper(
            resource.update_data_dock_resource_groups
        )


class SuperResourceGroupsHandlers(ApiBaseSync):
    """Super resource groups handlers API."""

    @property
    def with_raw_response(self) -> SuperResourceGroupsHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperResourceGroupsHandlersWithRawResponse(self)

    def list_data_dock_resource_groups(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockResourceGroupsResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/resource-groups`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/resource-groups",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, DataDockResourceGroupsResponse)

    def update_data_dock_resource_groups(
        self,
        data_dock_id: UUID,
        *,
        resource_groups: TrinoResourceGroups
        | TrinoResourceGroupsParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/resource-groups`."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/resource-groups",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockResourceGroupsRequestBody(
                        resource_groups=resource_groups,
                    ),
                    UpdateDataDockResourceGroupsRequestBody,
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


class SuperResourceGroupsHandlersWithRawResponse:
    """The methods of :class:`SuperResourceGroupsHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperResourceGroupsHandlers) -> None:
        self.list_data_dock_resource_groups = to_raw_response_wrapper(
            resource.list_data_dock_resource_groups
        )
        self.update_data_dock_resource_groups = to_raw_response_wrapper(
            resource.update_data_dock_resource_groups
        )
