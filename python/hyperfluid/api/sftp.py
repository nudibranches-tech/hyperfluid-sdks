# this file is @generated
"""Sftp API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSftpAccountRequest,
    PatchSftpAccountRequest,
    PatchSftpSettingsRequest,
    SftpAccess,
    SftpAccessLiteral,
    SftpAccountView,
    SftpBucketView,
    SftpExposure,
    SftpExposureLiteral,
    SftpKeyInput,
    SftpKeyView,
    SftpSettingsView,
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
        SftpKeyInputParam,
    )


class AsyncSftp(ApiBaseAsync):
    """Sftp API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSftpWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSftpWithRawResponse(self)

    async def list_harbor_sftp_accounts(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SftpAccountView]:
        """`GET /api/v1/harbors/{harbor_id}/sftp-accounts`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[SftpAccountView])

    async def create_harbor_sftp_account(
        self,
        harbor_id: UUID,
        *,
        access: SftpAccess | SftpAccessLiteral,
        authorized_keys: t.Sequence[SftpKeyInput | SftpKeyInputParam],
        bucket: str,
        login: str,
        allowed_source_cidrs: list[str] | None | Unset = UNSET,
        prefix: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`POST /api/v1/harbors/{harbor_id}/sftp-accounts`.

        :param allowed_source_cidrs: Absent: no restriction. `[]`: no source allowed.
        :param authorized_keys: At least one.
        :param bucket: An existing bucket of this environment.
        :param login: `^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable.
        :param prefix: Empty (the whole bucket), or canonical and `/`-terminated."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSftpAccountRequest(
                        access=access,
                        allowed_source_cidrs=allowed_source_cidrs,
                        authorized_keys=authorized_keys,
                        bucket=bucket,
                        login=login,
                        prefix=prefix,
                    ),
                    CreateSftpAccountRequest,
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
        return decode_response(response, SftpAccountView)

    async def retrieve_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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
        return decode_response(response, SftpAccountView)

    async def delete_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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

    async def update_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        access: SftpAccess | SftpAccessLiteral | None | Unset = UNSET,
        allowed_source_cidrs: list[str] | None | Unset = UNSET,
        bucket: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`.

        :param allowed_source_cidrs: Absent leaves the restriction alone; `null` lifts it; `[]` allows no source."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchSftpAccountRequest(
                        access=access,
                        allowed_source_cidrs=allowed_source_cidrs,
                        bucket=bucket,
                        prefix=prefix,
                    ),
                    PatchSftpAccountRequest,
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
        return decode_response(response, SftpAccountView)

    async def create_harbor_sftp_account_key(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        public_key: str,
        label: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpKeyView:
        """`POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys`.

        :param label: Shown in the list; the key's own comment when absent.
        :param public_key: One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SftpKeyInput(
                        label=label,
                        public_key=public_key,
                    ),
                    SftpKeyInput,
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
        return decode_response(response, SftpKeyView)

    async def delete_harbor_sftp_account_key(
        self,
        harbor_id: UUID,
        account_id: UUID,
        key_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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

    async def list_harbor_sftp_buckets(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SftpBucketView]:
        """`GET /api/v1/harbors/{harbor_id}/sftp-buckets`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[SftpBucketView])

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpSettingsView:
        """`GET /api/v1/organizations/{organization_id}/storage/sftp`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/sftp",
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
        return decode_response(response, SftpSettingsView)

    async def update(
        self,
        organization_id: UUID,
        *,
        exposure: SftpExposure | SftpExposureLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpSettingsView:
        """`PATCH /api/v1/organizations/{organization_id}/storage/sftp`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage/sftp",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchSftpSettingsRequest(
                        exposure=exposure,
                    ),
                    PatchSftpSettingsRequest,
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
        return decode_response(response, SftpSettingsView)


class AsyncSftpWithRawResponse:
    """The methods of :class:`AsyncSftp`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSftp) -> None:
        self.list_harbor_sftp_accounts = async_to_raw_response_wrapper(
            resource.list_harbor_sftp_accounts
        )
        self.create_harbor_sftp_account = async_to_raw_response_wrapper(
            resource.create_harbor_sftp_account
        )
        self.retrieve_harbor_sftp_account = async_to_raw_response_wrapper(
            resource.retrieve_harbor_sftp_account
        )
        self.delete_harbor_sftp_account = async_to_raw_response_wrapper(
            resource.delete_harbor_sftp_account
        )
        self.update_harbor_sftp_account = async_to_raw_response_wrapper(
            resource.update_harbor_sftp_account
        )
        self.create_harbor_sftp_account_key = async_to_raw_response_wrapper(
            resource.create_harbor_sftp_account_key
        )
        self.delete_harbor_sftp_account_key = async_to_raw_response_wrapper(
            resource.delete_harbor_sftp_account_key
        )
        self.list_harbor_sftp_buckets = async_to_raw_response_wrapper(
            resource.list_harbor_sftp_buckets
        )
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)


class Sftp(ApiBaseSync):
    """Sftp API."""

    @property
    def with_raw_response(self) -> SftpWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SftpWithRawResponse(self)

    def list_harbor_sftp_accounts(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SftpAccountView]:
        """`GET /api/v1/harbors/{harbor_id}/sftp-accounts`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[SftpAccountView])

    def create_harbor_sftp_account(
        self,
        harbor_id: UUID,
        *,
        access: SftpAccess | SftpAccessLiteral,
        authorized_keys: t.Sequence[SftpKeyInput | SftpKeyInputParam],
        bucket: str,
        login: str,
        allowed_source_cidrs: list[str] | None | Unset = UNSET,
        prefix: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`POST /api/v1/harbors/{harbor_id}/sftp-accounts`.

        :param allowed_source_cidrs: Absent: no restriction. `[]`: no source allowed.
        :param authorized_keys: At least one.
        :param bucket: An existing bucket of this environment.
        :param login: `^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable.
        :param prefix: Empty (the whole bucket), or canonical and `/`-terminated."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSftpAccountRequest(
                        access=access,
                        allowed_source_cidrs=allowed_source_cidrs,
                        authorized_keys=authorized_keys,
                        bucket=bucket,
                        login=login,
                        prefix=prefix,
                    ),
                    CreateSftpAccountRequest,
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
        return decode_response(response, SftpAccountView)

    def retrieve_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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
        return decode_response(response, SftpAccountView)

    def delete_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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

    def update_harbor_sftp_account(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        access: SftpAccess | SftpAccessLiteral | None | Unset = UNSET,
        allowed_source_cidrs: list[str] | None | Unset = UNSET,
        bucket: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpAccountView:
        """`PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`.

        :param allowed_source_cidrs: Absent leaves the restriction alone; `null` lifts it; `[]` allows no source."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchSftpAccountRequest(
                        access=access,
                        allowed_source_cidrs=allowed_source_cidrs,
                        bucket=bucket,
                        prefix=prefix,
                    ),
                    PatchSftpAccountRequest,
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
        return decode_response(response, SftpAccountView)

    def create_harbor_sftp_account_key(
        self,
        harbor_id: UUID,
        account_id: UUID,
        *,
        public_key: str,
        label: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpKeyView:
        """`POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys`.

        :param label: Shown in the list; the key's own comment when absent.
        :param public_key: One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SftpKeyInput(
                        label=label,
                        public_key=public_key,
                    ),
                    SftpKeyInput,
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
        return decode_response(response, SftpKeyView)

    def delete_harbor_sftp_account_key(
        self,
        harbor_id: UUID,
        account_id: UUID,
        key_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "account_id": encode_path_param(
                        "account_id", account_id, "simple", False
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

    def list_harbor_sftp_buckets(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SftpBucketView]:
        """`GET /api/v1/harbors/{harbor_id}/sftp-buckets`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/sftp-buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[SftpBucketView])

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpSettingsView:
        """`GET /api/v1/organizations/{organization_id}/storage/sftp`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/sftp",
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
        return decode_response(response, SftpSettingsView)

    def update(
        self,
        organization_id: UUID,
        *,
        exposure: SftpExposure | SftpExposureLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SftpSettingsView:
        """`PATCH /api/v1/organizations/{organization_id}/storage/sftp`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage/sftp",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchSftpSettingsRequest(
                        exposure=exposure,
                    ),
                    PatchSftpSettingsRequest,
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
        return decode_response(response, SftpSettingsView)


class SftpWithRawResponse:
    """The methods of :class:`Sftp`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Sftp) -> None:
        self.list_harbor_sftp_accounts = to_raw_response_wrapper(
            resource.list_harbor_sftp_accounts
        )
        self.create_harbor_sftp_account = to_raw_response_wrapper(
            resource.create_harbor_sftp_account
        )
        self.retrieve_harbor_sftp_account = to_raw_response_wrapper(
            resource.retrieve_harbor_sftp_account
        )
        self.delete_harbor_sftp_account = to_raw_response_wrapper(
            resource.delete_harbor_sftp_account
        )
        self.update_harbor_sftp_account = to_raw_response_wrapper(
            resource.update_harbor_sftp_account
        )
        self.create_harbor_sftp_account_key = to_raw_response_wrapper(
            resource.create_harbor_sftp_account_key
        )
        self.delete_harbor_sftp_account_key = to_raw_response_wrapper(
            resource.delete_harbor_sftp_account_key
        )
        self.list_harbor_sftp_buckets = to_raw_response_wrapper(
            resource.list_harbor_sftp_buckets
        )
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
