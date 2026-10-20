# this file is @generated
"""Console config API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    GetConsoleConfigResponse,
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


class AsyncConsoleConfig(ApiBaseAsync):
    """Console config API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncConsoleConfigWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncConsoleConfigWithRawResponse(self)

    async def retrieve_config(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetConsoleConfigResponse:
        """`GET /api/v1/config`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/config",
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
        return decode_response(response, GetConsoleConfigResponse)


class AsyncConsoleConfigWithRawResponse:
    """The methods of :class:`AsyncConsoleConfig`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncConsoleConfig) -> None:
        self.retrieve_config = async_to_raw_response_wrapper(resource.retrieve_config)


class ConsoleConfig(ApiBaseSync):
    """Console config API."""

    @property
    def with_raw_response(self) -> ConsoleConfigWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ConsoleConfigWithRawResponse(self)

    def retrieve_config(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetConsoleConfigResponse:
        """`GET /api/v1/config`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/config",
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
        return decode_response(response, GetConsoleConfigResponse)


class ConsoleConfigWithRawResponse:
    """The methods of :class:`ConsoleConfig`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ConsoleConfig) -> None:
        self.retrieve_config = to_raw_response_wrapper(resource.retrieve_config)
