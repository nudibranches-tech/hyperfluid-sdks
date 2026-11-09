# this file is @generated
"""Dev workstations terminals API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RenameTerminalRequest,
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
        RenameTerminalRequestParam,
    )


class AsyncDevWorkstationsTerminals(ApiBaseAsync):
    """Dev workstations terminals API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsTerminalsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsTerminalsWithRawResponse(self)

    async def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[str]:
        """`GET /api/dev/workstations/{id}/terminals`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/terminals",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[str])

    async def delete(
        self,
        id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/dev/workstations/{id}/terminals/{name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/terminals/{name}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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

    async def update(
        self,
        id: UUID,
        name: str,
        body: RenameTerminalRequest | RenameTerminalRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[str]:
        """`PATCH /api/dev/workstations/{id}/terminals/{name}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/workstations/{id}/terminals/{name}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "name": name,
                },
                json_body=to_json_value(body, RenameTerminalRequest),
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
        return decode_response(response, list[str])


class AsyncDevWorkstationsTerminalsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsTerminals`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsTerminals) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class DevWorkstationsTerminals(ApiBaseSync):
    """Dev workstations terminals API."""

    @property
    def with_raw_response(self) -> DevWorkstationsTerminalsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsTerminalsWithRawResponse(self)

    def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[str]:
        """`GET /api/dev/workstations/{id}/terminals`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/terminals",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[str])

    def delete(
        self,
        id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/dev/workstations/{id}/terminals/{name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/terminals/{name}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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

    def update(
        self,
        id: UUID,
        name: str,
        body: RenameTerminalRequest | RenameTerminalRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[str]:
        """`PATCH /api/dev/workstations/{id}/terminals/{name}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/workstations/{id}/terminals/{name}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "name": name,
                },
                json_body=to_json_value(body, RenameTerminalRequest),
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
        return decode_response(response, list[str])


class DevWorkstationsTerminalsWithRawResponse:
    """The methods of :class:`DevWorkstationsTerminals`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsTerminals) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
