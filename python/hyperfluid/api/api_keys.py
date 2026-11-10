# this file is @generated
"""Api keys API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApiKeyResponse,
    CreateApiKeyRequest,
    CreateApiKeyResponse,
    SetApiKeyRateLimitsRequest,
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
    pass


class AsyncApiKeys(ApiBaseAsync):
    """Api keys API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncApiKeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncApiKeysWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ApiKeyResponse]:
        """`GET /api/v1/organizations/{organization_id}/api-keys`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/api-keys",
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
        return decode_response(response, list[ApiKeyResponse])

    async def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        expires_in_days: int | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        scopes: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateApiKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/api-keys`.

        :param max_llm_rpm: Optional per-key inference rate ceilings (ADR-0040) — how much of the organization's own rate this key may use. Absent = no key-level ceiling; the org's ceiling and the platform policy still apply."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/api-keys",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateApiKeyRequest(
                        expires_in_days=expires_in_days,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        name=name,
                        scopes=scopes,
                    ),
                    CreateApiKeyRequest,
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
        return decode_response(response, CreateApiKeyResponse)

    async def revoke(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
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

    async def update_rate_limits(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApiKeyResponse:
        """`PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                json_body=to_json_value(
                    SetApiKeyRateLimitsRequest(
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                    ),
                    SetApiKeyRateLimitsRequest,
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
        return decode_response(response, ApiKeyResponse)


class AsyncApiKeysWithRawResponse:
    """The methods of :class:`AsyncApiKeys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncApiKeys) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.revoke = async_to_raw_response_wrapper(resource.revoke)
        self.update_rate_limits = async_to_raw_response_wrapper(
            resource.update_rate_limits
        )


class ApiKeys(ApiBaseSync):
    """Api keys API."""

    @property
    def with_raw_response(self) -> ApiKeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ApiKeysWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ApiKeyResponse]:
        """`GET /api/v1/organizations/{organization_id}/api-keys`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/api-keys",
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
        return decode_response(response, list[ApiKeyResponse])

    def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        expires_in_days: int | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        scopes: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateApiKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/api-keys`.

        :param max_llm_rpm: Optional per-key inference rate ceilings (ADR-0040) — how much of the organization's own rate this key may use. Absent = no key-level ceiling; the org's ceiling and the platform policy still apply."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/api-keys",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateApiKeyRequest(
                        expires_in_days=expires_in_days,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        name=name,
                        scopes=scopes,
                    ),
                    CreateApiKeyRequest,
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
        return decode_response(response, CreateApiKeyResponse)

    def revoke(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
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

    def update_rate_limits(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApiKeyResponse:
        """`PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                json_body=to_json_value(
                    SetApiKeyRateLimitsRequest(
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                    ),
                    SetApiKeyRateLimitsRequest,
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
        return decode_response(response, ApiKeyResponse)


class ApiKeysWithRawResponse:
    """The methods of :class:`ApiKeys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ApiKeys) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.revoke = to_raw_response_wrapper(resource.revoke)
        self.update_rate_limits = to_raw_response_wrapper(resource.update_rate_limits)
