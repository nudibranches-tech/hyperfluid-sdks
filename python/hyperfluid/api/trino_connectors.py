# this file is @generated
"""Trino connectors API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    TrinoConnectorDescriptorResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncTrinoConnectors(ApiBaseAsync):
    """Trino connectors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTrinoConnectorsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTrinoConnectorsWithRawResponse(self)

    async def list_organization_trino_connectors(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[TrinoConnectorDescriptorResponse]:
        """`GET /api/v1/organizations/{organization_id}/trino/connectors`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/trino/connectors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[TrinoConnectorDescriptorResponse])


class AsyncTrinoConnectorsWithRawResponse:
    """The methods of :class:`AsyncTrinoConnectors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTrinoConnectors) -> None:
        self.list_organization_trino_connectors = async_to_raw_response_wrapper(
            resource.list_organization_trino_connectors
        )


class TrinoConnectors(ApiBaseSync):
    """Trino connectors API."""

    @property
    def with_raw_response(self) -> TrinoConnectorsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TrinoConnectorsWithRawResponse(self)

    def list_organization_trino_connectors(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[TrinoConnectorDescriptorResponse]:
        """`GET /api/v1/organizations/{organization_id}/trino/connectors`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/trino/connectors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[TrinoConnectorDescriptorResponse])


class TrinoConnectorsWithRawResponse:
    """The methods of :class:`TrinoConnectors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TrinoConnectors) -> None:
        self.list_organization_trino_connectors = to_raw_response_wrapper(
            resource.list_organization_trino_connectors
        )
