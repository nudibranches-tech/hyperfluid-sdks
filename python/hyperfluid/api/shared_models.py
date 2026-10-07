# this file is @generated
"""Shared models API."""

from __future__ import annotations

import builtins
import typing as t

from .. import models as _models
from ..models import (
    SharedModelResponse,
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


class AsyncSharedModels(ApiBaseAsync):
    """Shared models API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSharedModelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSharedModelsWithRawResponse(self)

    async def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SharedModelResponse]:
        """`GET /api/v1/shared-models`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/shared-models",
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
        return decode_response(response, list[SharedModelResponse])

    async def retrieve(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SharedModelResponse:
        """`GET /api/v1/shared-models/{name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/shared-models/{name}",
                path_params={
                    "name": name,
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
        return decode_response(response, SharedModelResponse)


class AsyncSharedModelsWithRawResponse:
    """The methods of :class:`AsyncSharedModels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSharedModels) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class SharedModels(ApiBaseSync):
    """Shared models API."""

    @property
    def with_raw_response(self) -> SharedModelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SharedModelsWithRawResponse(self)

    def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SharedModelResponse]:
        """`GET /api/v1/shared-models`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/shared-models",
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
        return decode_response(response, list[SharedModelResponse])

    def retrieve(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SharedModelResponse:
        """`GET /api/v1/shared-models/{name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/shared-models/{name}",
                path_params={
                    "name": name,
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
        return decode_response(response, SharedModelResponse)


class SharedModelsWithRawResponse:
    """The methods of :class:`SharedModels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SharedModels) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
