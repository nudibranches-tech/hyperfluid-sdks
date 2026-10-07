# this file is @generated
"""App templates API."""

from __future__ import annotations

import builtins
import typing as t

from .. import models as _models
from ..models import (
    AppTemplateResponse,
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


class AsyncAppTemplates(ApiBaseAsync):
    """App templates API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAppTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAppTemplatesWithRawResponse(self)

    async def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AppTemplateResponse]:
        """`GET /api/v1/app-templates`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates",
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
        return decode_response(response, list[AppTemplateResponse])

    async def retrieve(
        self,
        name: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppTemplateResponse:
        """`GET /api/v1/app-templates/{name}/{version}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates/{name}/{version}",
                path_params={
                    "name": name,
                    "version": version,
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
        return decode_response(response, AppTemplateResponse)

    async def retrieve_crd(
        self,
        name: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`GET /api/v1/app-templates/{name}/{version}/crd`."""
        await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates/{name}/{version}/crd",
                path_params={
                    "name": name,
                    "version": version,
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


class AsyncAppTemplatesWithRawResponse:
    """The methods of :class:`AsyncAppTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAppTemplates) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)


class AppTemplates(ApiBaseSync):
    """App templates API."""

    @property
    def with_raw_response(self) -> AppTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AppTemplatesWithRawResponse(self)

    def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AppTemplateResponse]:
        """`GET /api/v1/app-templates`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates",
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
        return decode_response(response, list[AppTemplateResponse])

    def retrieve(
        self,
        name: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppTemplateResponse:
        """`GET /api/v1/app-templates/{name}/{version}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates/{name}/{version}",
                path_params={
                    "name": name,
                    "version": version,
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
        return decode_response(response, AppTemplateResponse)

    def retrieve_crd(
        self,
        name: str,
        version: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`GET /api/v1/app-templates/{name}/{version}/crd`."""
        self._request(
            ApiRequest(
                method="get",
                path="/api/v1/app-templates/{name}/{version}/crd",
                path_params={
                    "name": name,
                    "version": version,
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


class AppTemplatesWithRawResponse:
    """The methods of :class:`AppTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AppTemplates) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
