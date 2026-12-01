# this file is @generated
"""Managed postgre sq ls managed postgresqls API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ManagedPostgresqlResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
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
from .managed_postgre_sq_ls_managed_postgresqls_crd import (
    AsyncManagedPostgreSqLsManagedPostgresqlsCrd,
    AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse,
    ManagedPostgreSqLsManagedPostgresqlsCrd,
    ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse,
)
from .managed_postgre_sq_ls_managed_postgresqls_extensions import (
    AsyncManagedPostgreSqLsManagedPostgresqlsExtensions,
    AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse,
    ManagedPostgreSqLsManagedPostgresqlsExtensions,
    ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse,
)


class AsyncManagedPostgreSqLsManagedPostgresqls(ApiBaseAsync):
    """Managed postgre sq ls managed postgresqls API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> AsyncManagedPostgreSqLsManagedPostgresqlsCrd:
        """The crd API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsCrd(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def extensions(self) -> AsyncManagedPostgreSqLsManagedPostgresqlsExtensions:
        """The extensions API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsExtensions(
            self._cfg, self._httpx_client
        )

    async def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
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
        return decode_response(response, ManagedPostgresqlResponse)

    async def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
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
        return AsyncEventStream(response)


class AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLsManagedPostgresqls) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)

    @property
    def crd(self) -> AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
        """The crd API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse(
            self._resource.crd
        )

    @property
    def extensions(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """The extensions API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(
            self._resource.extensions
        )


class ManagedPostgreSqLsManagedPostgresqls(ApiBaseSync):
    """Managed postgre sq ls managed postgresqls API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsManagedPostgresqlsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> ManagedPostgreSqLsManagedPostgresqlsCrd:
        """The crd API."""
        return ManagedPostgreSqLsManagedPostgresqlsCrd(self._cfg, self._httpx_client)

    @functools.cached_property
    def extensions(self) -> ManagedPostgreSqLsManagedPostgresqlsExtensions:
        """The extensions API."""
        return ManagedPostgreSqLsManagedPostgresqlsExtensions(
            self._cfg, self._httpx_client
        )

    def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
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
        return decode_response(response, ManagedPostgresqlResponse)

    def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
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
        return EventStream(response)


class ManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsManagedPostgresqls`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLsManagedPostgresqls) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)

    @property
    def crd(self) -> ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse:
        """The crd API."""
        return ManagedPostgreSqLsManagedPostgresqlsCrdWithRawResponse(
            self._resource.crd
        )

    @property
    def extensions(
        self,
    ) -> ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse:
        """The extensions API."""
        return ManagedPostgreSqLsManagedPostgresqlsExtensionsWithRawResponse(
            self._resource.extensions
        )
