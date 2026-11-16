# this file is @generated
"""Dev workstations scm credential API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DevWorkstationResponse,
    RefreshWorkstationScmCredentialRequest,
    ReplaceWorkstationScmCredentialRequest,
    ScmTokenVerification,
    VerifyScmTokenRequest,
    WorkstationScmCredentialHealth,
    WorkstationScmCredentialRefreshResponse,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    pass


class AsyncDevWorkstationsScmCredential(ApiBaseAsync):
    """Dev workstations scm credential API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsScmCredentialWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsScmCredentialWithRawResponse(self)

    async def update_dev_workstation_scm_credential(
        self,
        id: UUID,
        *,
        scm_secret_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationResponse:
        """`PUT /api/dev/workstations/{id}/scm-credential`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/scm-credential",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    ReplaceWorkstationScmCredentialRequest(
                        scm_secret_id=scm_secret_id,
                    ),
                    ReplaceWorkstationScmCredentialRequest,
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
        return decode_response(response, DevWorkstationResponse)

    async def check_health(
        self,
        id: UUID,
        *,
        refresh: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialHealth:
        """`GET /api/dev/workstations/{id}/scm-credential/health`.

        :param refresh: Bypass the 60 s cache and ask the forge and the pod again. At most once per 10 s per workstation; inside that window the cached answer is returned."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/scm-credential/health",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "refresh": refresh,
                    },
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
        return decode_response(response, WorkstationScmCredentialHealth)

    async def refresh_scm_credential(
        self,
        id: UUID,
        *,
        remint: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialRefreshResponse:
        """`POST /api/dev/workstations/{id}/scm-credential/refresh`.

        :param remint: Mint a new Forgejo token instead of re-applying the stored one. Minted credentials only; the previous token stays valid (#3603)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/refresh",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    RefreshWorkstationScmCredentialRequest(
                        remint=remint,
                    ),
                    RefreshWorkstationScmCredentialRequest,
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
        return decode_response(response, WorkstationScmCredentialRefreshResponse)

    async def scm_credential_restart_dev_workstation(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialRefreshResponse:
        """`POST /api/dev/workstations/{id}/scm-credential/restart`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/restart",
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
        return decode_response(response, WorkstationScmCredentialRefreshResponse)

    async def verify_scm_token(
        self,
        id: UUID,
        *,
        token: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ScmTokenVerification:
        """`POST /api/dev/workstations/{id}/scm-credential/verify`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/verify",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    VerifyScmTokenRequest(
                        token=token,
                    ),
                    VerifyScmTokenRequest,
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
        return decode_response(response, ScmTokenVerification)


class AsyncDevWorkstationsScmCredentialWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsScmCredential`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsScmCredential) -> None:
        self.update_dev_workstation_scm_credential = async_to_raw_response_wrapper(
            resource.update_dev_workstation_scm_credential
        )
        self.check_health = async_to_raw_response_wrapper(resource.check_health)
        self.refresh_scm_credential = async_to_raw_response_wrapper(
            resource.refresh_scm_credential
        )
        self.scm_credential_restart_dev_workstation = async_to_raw_response_wrapper(
            resource.scm_credential_restart_dev_workstation
        )
        self.verify_scm_token = async_to_raw_response_wrapper(resource.verify_scm_token)


class DevWorkstationsScmCredential(ApiBaseSync):
    """Dev workstations scm credential API."""

    @property
    def with_raw_response(self) -> DevWorkstationsScmCredentialWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsScmCredentialWithRawResponse(self)

    def update_dev_workstation_scm_credential(
        self,
        id: UUID,
        *,
        scm_secret_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationResponse:
        """`PUT /api/dev/workstations/{id}/scm-credential`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/scm-credential",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    ReplaceWorkstationScmCredentialRequest(
                        scm_secret_id=scm_secret_id,
                    ),
                    ReplaceWorkstationScmCredentialRequest,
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
        return decode_response(response, DevWorkstationResponse)

    def check_health(
        self,
        id: UUID,
        *,
        refresh: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialHealth:
        """`GET /api/dev/workstations/{id}/scm-credential/health`.

        :param refresh: Bypass the 60 s cache and ask the forge and the pod again. At most once per 10 s per workstation; inside that window the cached answer is returned."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/scm-credential/health",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "refresh": refresh,
                    },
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
        return decode_response(response, WorkstationScmCredentialHealth)

    def refresh_scm_credential(
        self,
        id: UUID,
        *,
        remint: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialRefreshResponse:
        """`POST /api/dev/workstations/{id}/scm-credential/refresh`.

        :param remint: Mint a new Forgejo token instead of re-applying the stored one. Minted credentials only; the previous token stays valid (#3603)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/refresh",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    RefreshWorkstationScmCredentialRequest(
                        remint=remint,
                    ),
                    RefreshWorkstationScmCredentialRequest,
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
        return decode_response(response, WorkstationScmCredentialRefreshResponse)

    def scm_credential_restart_dev_workstation(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationScmCredentialRefreshResponse:
        """`POST /api/dev/workstations/{id}/scm-credential/restart`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/restart",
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
        return decode_response(response, WorkstationScmCredentialRefreshResponse)

    def verify_scm_token(
        self,
        id: UUID,
        *,
        token: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ScmTokenVerification:
        """`POST /api/dev/workstations/{id}/scm-credential/verify`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/scm-credential/verify",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    VerifyScmTokenRequest(
                        token=token,
                    ),
                    VerifyScmTokenRequest,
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
        return decode_response(response, ScmTokenVerification)


class DevWorkstationsScmCredentialWithRawResponse:
    """The methods of :class:`DevWorkstationsScmCredential`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsScmCredential) -> None:
        self.update_dev_workstation_scm_credential = to_raw_response_wrapper(
            resource.update_dev_workstation_scm_credential
        )
        self.check_health = to_raw_response_wrapper(resource.check_health)
        self.refresh_scm_credential = to_raw_response_wrapper(
            resource.refresh_scm_credential
        )
        self.scm_credential_restart_dev_workstation = to_raw_response_wrapper(
            resource.scm_credential_restart_dev_workstation
        )
        self.verify_scm_token = to_raw_response_wrapper(resource.verify_scm_token)
