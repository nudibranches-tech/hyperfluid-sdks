# this file is @generated
"""Managed postgre sq ls managed postgresqls extensions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ExtensionRequestItem,
    ManagedPostgresqlExtensionsResponse,
    SetManagedPostgresqlExtensionsRequestBody,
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
        ExtensionRequestItemParam,
    )


class AsyncManagedPostgreSqLsManagedPostgresqlsExtensions(ApiBaseAsync):
    """Managed postgre sq ls managed postgresqls extensions API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlExtensionsResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlExtensionsResponse)

    async def update(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extensions: t.Sequence[ExtensionRequestItem | ExtensionRequestItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`.

        :param extensions: The complete declared list. An installed extension left out of it stays installed and is reported `unmanaged`; dropping is `ensure: absent`."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetManagedPostgresqlExtensionsRequestBody(
                        extensions=extensions,
                    ),
                    SetManagedPostgresqlExtensionsRequestBody,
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


class AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsManagedPostgresqlsExtensions`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: AsyncManagedPostgreSqLsManagedPostgresqlsExtensions
    ) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class ManagedPostgreSqLsManagedPostgresqlsExtensions(ApiBaseSync):
    """Managed postgre sq ls managed postgresqls extensions API."""

    @property
    def with_raw_response(
        self,
    ) -> ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlExtensionsResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlExtensionsResponse)

    def update(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extensions: t.Sequence[ExtensionRequestItem | ExtensionRequestItemParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`.

        :param extensions: The complete declared list. An installed extension left out of it stays installed and is reported `unmanaged`; dropping is `ensure: absent`."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetManagedPostgresqlExtensionsRequestBody(
                        extensions=extensions,
                    ),
                    SetManagedPostgresqlExtensionsRequestBody,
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


class ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsManagedPostgresqlsExtensions`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: ManagedPostgreSqLsManagedPostgresqlsExtensions
    ) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
