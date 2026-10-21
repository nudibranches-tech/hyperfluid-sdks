# this file is @generated
"""Cli API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    CliVersionResponse,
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


class AsyncCli(ApiBaseAsync):
    """Cli API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCliWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCliWithRawResponse(self)

    async def retrieve_version(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CliVersionResponse:
        """`GET /api/v1/cli/version`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/cli/version",
                security=[],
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
        return decode_response(response, CliVersionResponse)


class AsyncCliWithRawResponse:
    """The methods of :class:`AsyncCli`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCli) -> None:
        self.retrieve_version = async_to_raw_response_wrapper(resource.retrieve_version)


class Cli(ApiBaseSync):
    """Cli API."""

    @property
    def with_raw_response(self) -> CliWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CliWithRawResponse(self)

    def retrieve_version(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CliVersionResponse:
        """`GET /api/v1/cli/version`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/cli/version",
                security=[],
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
        return decode_response(response, CliVersionResponse)


class CliWithRawResponse:
    """The methods of :class:`Cli`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Cli) -> None:
        self.retrieve_version = to_raw_response_wrapper(resource.retrieve_version)
