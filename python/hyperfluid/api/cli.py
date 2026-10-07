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

    async def download_darwin_aarch64(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-darwin-aarch64`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-aarch64",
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
        return response.content

    async def download_darwin_aarch64_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-darwin-aarch64.sha256`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-aarch64.sha256",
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
        return response.text

    async def download_darwin_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-darwin-x86_64`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-x86_64",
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
        return response.content

    async def download_darwin_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-darwin-x86_64.sha256`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-x86_64.sha256",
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
        return response.text

    async def download_aarch64(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-linux-aarch64`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-aarch64",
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
        return response.content

    async def download_aarch64_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-linux-aarch64.sha256`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-aarch64.sha256",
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
        return response.text

    async def download_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-linux-x86_64`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-x86_64",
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
        return response.content

    async def download_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-linux-x86_64.sha256`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-x86_64.sha256",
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
        return response.text

    async def download_windows_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-windows-x86_64.exe`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-windows-x86_64.exe",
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
        return response.content

    async def download_windows_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-windows-x86_64.exe.sha256`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-windows-x86_64.exe.sha256",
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
        return response.text

    async def download_install_ps1(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/install.ps1`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/install.ps1",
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
        return response.text

    async def download_install_sh(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/install.sh`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/downloads/install.sh",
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
        return response.text


class AsyncCliWithRawResponse:
    """The methods of :class:`AsyncCli`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCli) -> None:
        self.retrieve_version = async_to_raw_response_wrapper(resource.retrieve_version)
        self.download_darwin_aarch64 = async_to_raw_response_wrapper(
            resource.download_darwin_aarch64
        )
        self.download_darwin_aarch64_sha256 = async_to_raw_response_wrapper(
            resource.download_darwin_aarch64_sha256
        )
        self.download_darwin_x86 = async_to_raw_response_wrapper(
            resource.download_darwin_x86
        )
        self.download_darwin_x86_sha256 = async_to_raw_response_wrapper(
            resource.download_darwin_x86_sha256
        )
        self.download_aarch64 = async_to_raw_response_wrapper(resource.download_aarch64)
        self.download_aarch64_sha256 = async_to_raw_response_wrapper(
            resource.download_aarch64_sha256
        )
        self.download_x86 = async_to_raw_response_wrapper(resource.download_x86)
        self.download_x86_sha256 = async_to_raw_response_wrapper(
            resource.download_x86_sha256
        )
        self.download_windows_x86 = async_to_raw_response_wrapper(
            resource.download_windows_x86
        )
        self.download_windows_x86_sha256 = async_to_raw_response_wrapper(
            resource.download_windows_x86_sha256
        )
        self.download_install_ps1 = async_to_raw_response_wrapper(
            resource.download_install_ps1
        )
        self.download_install_sh = async_to_raw_response_wrapper(
            resource.download_install_sh
        )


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

    def download_darwin_aarch64(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-darwin-aarch64`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-aarch64",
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
        return response.content

    def download_darwin_aarch64_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-darwin-aarch64.sha256`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-aarch64.sha256",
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
        return response.text

    def download_darwin_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-darwin-x86_64`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-x86_64",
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
        return response.content

    def download_darwin_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-darwin-x86_64.sha256`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-darwin-x86_64.sha256",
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
        return response.text

    def download_aarch64(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-linux-aarch64`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-aarch64",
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
        return response.content

    def download_aarch64_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-linux-aarch64.sha256`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-aarch64.sha256",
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
        return response.text

    def download_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-linux-x86_64`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-x86_64",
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
        return response.content

    def download_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-linux-x86_64.sha256`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-linux-x86_64.sha256",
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
        return response.text

    def download_windows_x86(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /downloads/hfctl-windows-x86_64.exe`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-windows-x86_64.exe",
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
        return response.content

    def download_windows_x86_sha256(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/hfctl-windows-x86_64.exe.sha256`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/hfctl-windows-x86_64.exe.sha256",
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
        return response.text

    def download_install_ps1(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/install.ps1`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/install.ps1",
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
        return response.text

    def download_install_sh(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /downloads/install.sh`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/downloads/install.sh",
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
        return response.text


class CliWithRawResponse:
    """The methods of :class:`Cli`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Cli) -> None:
        self.retrieve_version = to_raw_response_wrapper(resource.retrieve_version)
        self.download_darwin_aarch64 = to_raw_response_wrapper(
            resource.download_darwin_aarch64
        )
        self.download_darwin_aarch64_sha256 = to_raw_response_wrapper(
            resource.download_darwin_aarch64_sha256
        )
        self.download_darwin_x86 = to_raw_response_wrapper(resource.download_darwin_x86)
        self.download_darwin_x86_sha256 = to_raw_response_wrapper(
            resource.download_darwin_x86_sha256
        )
        self.download_aarch64 = to_raw_response_wrapper(resource.download_aarch64)
        self.download_aarch64_sha256 = to_raw_response_wrapper(
            resource.download_aarch64_sha256
        )
        self.download_x86 = to_raw_response_wrapper(resource.download_x86)
        self.download_x86_sha256 = to_raw_response_wrapper(resource.download_x86_sha256)
        self.download_windows_x86 = to_raw_response_wrapper(
            resource.download_windows_x86
        )
        self.download_windows_x86_sha256 = to_raw_response_wrapper(
            resource.download_windows_x86_sha256
        )
        self.download_install_ps1 = to_raw_response_wrapper(
            resource.download_install_ps1
        )
        self.download_install_sh = to_raw_response_wrapper(resource.download_install_sh)
