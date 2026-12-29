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
    UpdateApiKeyRequest,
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
        data_tags: builtins.list[str] | None | Unset = UNSET,
        default_lane: str | None | Unset = UNSET,
        expires_in_days: int | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        month_tokens: int | None | Unset = UNSET,
        off_peak_only: bool | None | Unset = UNSET,
        personal: bool | None | Unset = UNSET,
        scopes: builtins.list[str] | None = None,
        slot_tokens: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateApiKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/api-keys`.

        :param data_tags: Data tags bound to the key, for example `sante`: every call made with the key is served only by sites that meet what the tag requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs the `api_key:set_data_tags` permission (403 without it). Whether a tag exists is the gateway's to say: an unknown tag answers `400 unknown_data_tag` on the first call. Absent or empty: no tag.
        :param default_lane: The lane (`interactive` or `batch`) the key's calls take when the call names none.
        :param harbor_id: The environment (harbor) the key is bound to, for the LLM token budgets. It must belong to the organization, is fixed at creation, and is REQUIRED once the organization has an environment-scoped token budget: an unbound key would otherwise be a way out of it. Absent on an organization with no such budget: the key counts under the `unassigned` environment.
        :param max_llm_rpm: Optional per-key inference rate ceilings — how much of the organization's own rate this key may use. Absent = no key-level ceiling; the org's ceiling and the platform policy still apply.
        :param month_tokens: Tokens the key may count per calendar month. Same rules as `slot_tokens`.
        :param off_peak_only: Refuse the key outside the off-peak windows.
        :param personal: A personal key acts for the user creating it: its traffic also counts against their user token budget. `false`: an organization key, for an application, limited on its own, which needs `api_key:create_organization_key`. Absent: personal for a user, organization for a service account (which cannot hold a personal key).
        :param slot_tokens: Tokens an organization key may count per 2h slot, stored as the organization's own `api_key` budget. Positive, not above the contract, its environment's budget nor the organization budget. Refused on a personal key, which draws on its owner's user limit."""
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
                        data_tags=data_tags,
                        default_lane=default_lane,
                        expires_in_days=expires_in_days,
                        harbor_id=harbor_id,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        month_tokens=month_tokens,
                        name=name,
                        off_peak_only=off_peak_only,
                        personal=personal,
                        scopes=scopes,
                        slot_tokens=slot_tokens,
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

    async def update(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        default_lane: str | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        month_tokens: int | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        off_peak_only: bool | None | Unset = UNSET,
        scopes: builtins.list[str] | None | Unset = UNSET,
        slot_tokens: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApiKeyResponse:
        """`PATCH /api/v1/organizations/{organization_id}/api-keys/{key_id}`.

        :param default_lane: The lane (`interactive` or `batch`) the key's calls take when the call names none.
        :param max_llm_rpm: This organization's own requests-per-minute ceiling for the key.
        :param max_llm_tpm: This organization's own tokens-per-minute ceiling for the key.
        :param month_tokens: Tokens this key may count per calendar month. Same rules as `slot_tokens`.
        :param name: The new name. A key cannot lose its name: `null` is refused (400), and so is a name reserved for keys the platform manages. A key the platform manages (`managed` on the key) cannot be renamed (409).
        :param off_peak_only: Refuse the key outside the off-peak windows. A flag has no "removed" state: `null` reads as omitted.
        :param scopes: What the key may call, replacing the whole list: `model:*` or `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for tool servers. A key cannot have none: `null` and an empty list are refused (400). Every tool server named needs `mcp_server:invoke` on it (403 without it). Refused for a managed key (409), like `name`.
        :param slot_tokens: Tokens this organization key may count per 2h slot, stored as the organization's own `api_key` budget. Same rules as on creation; `null` removes it, on a personal key too."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateApiKeyRequest(
                        default_lane=default_lane,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        month_tokens=month_tokens,
                        name=name,
                        off_peak_only=off_peak_only,
                        scopes=scopes,
                        slot_tokens=slot_tokens,
                    ),
                    UpdateApiKeyRequest,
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
        self.update = async_to_raw_response_wrapper(resource.update)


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
        data_tags: builtins.list[str] | None | Unset = UNSET,
        default_lane: str | None | Unset = UNSET,
        expires_in_days: int | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        month_tokens: int | None | Unset = UNSET,
        off_peak_only: bool | None | Unset = UNSET,
        personal: bool | None | Unset = UNSET,
        scopes: builtins.list[str] | None = None,
        slot_tokens: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateApiKeyResponse:
        """`POST /api/v1/organizations/{organization_id}/api-keys`.

        :param data_tags: Data tags bound to the key, for example `sante`: every call made with the key is served only by sites that meet what the tag requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs the `api_key:set_data_tags` permission (403 without it). Whether a tag exists is the gateway's to say: an unknown tag answers `400 unknown_data_tag` on the first call. Absent or empty: no tag.
        :param default_lane: The lane (`interactive` or `batch`) the key's calls take when the call names none.
        :param harbor_id: The environment (harbor) the key is bound to, for the LLM token budgets. It must belong to the organization, is fixed at creation, and is REQUIRED once the organization has an environment-scoped token budget: an unbound key would otherwise be a way out of it. Absent on an organization with no such budget: the key counts under the `unassigned` environment.
        :param max_llm_rpm: Optional per-key inference rate ceilings — how much of the organization's own rate this key may use. Absent = no key-level ceiling; the org's ceiling and the platform policy still apply.
        :param month_tokens: Tokens the key may count per calendar month. Same rules as `slot_tokens`.
        :param off_peak_only: Refuse the key outside the off-peak windows.
        :param personal: A personal key acts for the user creating it: its traffic also counts against their user token budget. `false`: an organization key, for an application, limited on its own, which needs `api_key:create_organization_key`. Absent: personal for a user, organization for a service account (which cannot hold a personal key).
        :param slot_tokens: Tokens an organization key may count per 2h slot, stored as the organization's own `api_key` budget. Positive, not above the contract, its environment's budget nor the organization budget. Refused on a personal key, which draws on its owner's user limit."""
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
                        data_tags=data_tags,
                        default_lane=default_lane,
                        expires_in_days=expires_in_days,
                        harbor_id=harbor_id,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        month_tokens=month_tokens,
                        name=name,
                        off_peak_only=off_peak_only,
                        personal=personal,
                        scopes=scopes,
                        slot_tokens=slot_tokens,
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

    def update(
        self,
        organization_id: UUID,
        key_id: UUID,
        *,
        default_lane: str | None | Unset = UNSET,
        max_llm_rpm: int | None | Unset = UNSET,
        max_llm_tpm: int | None | Unset = UNSET,
        month_tokens: int | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        off_peak_only: bool | None | Unset = UNSET,
        scopes: builtins.list[str] | None | Unset = UNSET,
        slot_tokens: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApiKeyResponse:
        """`PATCH /api/v1/organizations/{organization_id}/api-keys/{key_id}`.

        :param default_lane: The lane (`interactive` or `batch`) the key's calls take when the call names none.
        :param max_llm_rpm: This organization's own requests-per-minute ceiling for the key.
        :param max_llm_tpm: This organization's own tokens-per-minute ceiling for the key.
        :param month_tokens: Tokens this key may count per calendar month. Same rules as `slot_tokens`.
        :param name: The new name. A key cannot lose its name: `null` is refused (400), and so is a name reserved for keys the platform manages. A key the platform manages (`managed` on the key) cannot be renamed (409).
        :param off_peak_only: Refuse the key outside the off-peak windows. A flag has no "removed" state: `null` reads as omitted.
        :param scopes: What the key may call, replacing the whole list: `model:*` or `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for tool servers. A key cannot have none: `null` and an empty list are refused (400). Every tool server named needs `mcp_server:invoke` on it (403 without it). Refused for a managed key (409), like `name`.
        :param slot_tokens: Tokens this organization key may count per 2h slot, stored as the organization's own `api_key` budget. Same rules as on creation; `null` removes it, on a personal key too."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/api-keys/{key_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateApiKeyRequest(
                        default_lane=default_lane,
                        max_llm_rpm=max_llm_rpm,
                        max_llm_tpm=max_llm_tpm,
                        month_tokens=month_tokens,
                        name=name,
                        off_peak_only=off_peak_only,
                        scopes=scopes,
                        slot_tokens=slot_tokens,
                    ),
                    UpdateApiKeyRequest,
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
        self.update = to_raw_response_wrapper(resource.update)
