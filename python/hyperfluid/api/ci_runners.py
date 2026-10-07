# this file is @generated
"""Ci runners API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    RunnerFlavorCatalogResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncCiRunners(ApiBaseAsync):
    """Ci runners API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCiRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCiRunnersWithRawResponse(self)

    async def list_runner_flavors(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunnerFlavorCatalogResponse:
        """`GET /api/v1/ci/runner-flavors`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/ci/runner-flavors",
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
        return decode_response(response, RunnerFlavorCatalogResponse)


class AsyncCiRunnersWithRawResponse:
    """The methods of :class:`AsyncCiRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCiRunners) -> None:
        self.list_runner_flavors = async_to_raw_response_wrapper(
            resource.list_runner_flavors
        )


class CiRunners(ApiBaseSync):
    """Ci runners API."""

    @property
    def with_raw_response(self) -> CiRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CiRunnersWithRawResponse(self)

    def list_runner_flavors(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunnerFlavorCatalogResponse:
        """`GET /api/v1/ci/runner-flavors`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/ci/runner-flavors",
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
        return decode_response(response, RunnerFlavorCatalogResponse)


class CiRunnersWithRawResponse:
    """The methods of :class:`CiRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CiRunners) -> None:
        self.list_runner_flavors = to_raw_response_wrapper(resource.list_runner_flavors)
