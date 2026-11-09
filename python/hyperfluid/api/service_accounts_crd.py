# this file is @generated
"""Service accounts crd API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateServiceAccountCrdRequestBody,
    ServiceAccount,
    ServiceAccountCrdConfig,
    UpdateServiceAccountCrdRequestBody,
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


class AsyncServiceAccountsCrd(ApiBaseAsync):
    """Service accounts crd API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncServiceAccountsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncServiceAccountsCrdWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        *,
        client_id: str,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        public_client: bool | None | Unset = UNSET,
        redirect_uris: list[str] | None | Unset = UNSET,
        web_origins: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccount:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/crd`.

        :param client_id: The Keycloak client id, also the name of the `ServiceAccount` resource: lowercase letters, digits and hyphens. Clients usually derive it from `display_name` as a slug.
        :param display_name: Human-readable name shown in the console; any characters. Defaults to `client_id`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateServiceAccountCrdRequestBody(
                        client_id=client_id,
                        description=description,
                        display_name=display_name,
                        enabled=enabled,
                        public_client=public_client,
                        redirect_uris=redirect_uris,
                        web_origins=web_origins,
                    ),
                    CreateServiceAccountCrdRequestBody,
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
        return decode_response(response, ServiceAccount)

    async def retrieve(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """Read the Keycloak-client settings of a service account.

        These live on the `ServiceAccount` CRD, not in the console database: the
        database row holds identity and credential location, the CRD holds the
        desired client configuration the operator reconciles into Keycloak."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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
        return decode_response(response, ServiceAccountCrdConfig)

    async def update(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        enabled: bool,
        public_client: bool,
        redirect_uris: list[str],
        web_origins: list[str],
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`.

        :param public_client: `true` switches the client to browser flow: it authenticates without a secret, and its stored credentials are dropped."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
                },
                json_body=to_json_value(
                    UpdateServiceAccountCrdRequestBody(
                        description=description,
                        enabled=enabled,
                        public_client=public_client,
                        redirect_uris=redirect_uris,
                        web_origins=web_origins,
                    ),
                    UpdateServiceAccountCrdRequestBody,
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
        return decode_response(response, ServiceAccountCrdConfig)

    async def delete(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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

    async def rotate_secret(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """Request a new Keycloak client secret for a service account.

        Records the request on the CRD and returns immediately — the operator does
        the rotation and republishes the credentials to the secret store. Poll the
        client configuration endpoint and wait for `secret_rotation_pending` to clear
        before downloading the new credentials.

        The previous secret stops working as soon as the operator applies this, so
        every consumer has to be handed the new one."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}/rotate-secret",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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
        return decode_response(response, ServiceAccountCrdConfig)


class AsyncServiceAccountsCrdWithRawResponse:
    """The methods of :class:`AsyncServiceAccountsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncServiceAccountsCrd) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.rotate_secret = async_to_raw_response_wrapper(resource.rotate_secret)


class ServiceAccountsCrd(ApiBaseSync):
    """Service accounts crd API."""

    @property
    def with_raw_response(self) -> ServiceAccountsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ServiceAccountsCrdWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        *,
        client_id: str,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        public_client: bool | None | Unset = UNSET,
        redirect_uris: list[str] | None | Unset = UNSET,
        web_origins: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccount:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/crd`.

        :param client_id: The Keycloak client id, also the name of the `ServiceAccount` resource: lowercase letters, digits and hyphens. Clients usually derive it from `display_name` as a slug.
        :param display_name: Human-readable name shown in the console; any characters. Defaults to `client_id`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateServiceAccountCrdRequestBody(
                        client_id=client_id,
                        description=description,
                        display_name=display_name,
                        enabled=enabled,
                        public_client=public_client,
                        redirect_uris=redirect_uris,
                        web_origins=web_origins,
                    ),
                    CreateServiceAccountCrdRequestBody,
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
        return decode_response(response, ServiceAccount)

    def retrieve(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """Read the Keycloak-client settings of a service account.

        These live on the `ServiceAccount` CRD, not in the console database: the
        database row holds identity and credential location, the CRD holds the
        desired client configuration the operator reconciles into Keycloak."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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
        return decode_response(response, ServiceAccountCrdConfig)

    def update(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        enabled: bool,
        public_client: bool,
        redirect_uris: list[str],
        web_origins: list[str],
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`.

        :param public_client: `true` switches the client to browser flow: it authenticates without a secret, and its stored credentials are dropped."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
                },
                json_body=to_json_value(
                    UpdateServiceAccountCrdRequestBody(
                        description=description,
                        enabled=enabled,
                        public_client=public_client,
                        redirect_uris=redirect_uris,
                        web_origins=web_origins,
                    ),
                    UpdateServiceAccountCrdRequestBody,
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
        return decode_response(response, ServiceAccountCrdConfig)

    def delete(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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

    def rotate_secret(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountCrdConfig:
        """Request a new Keycloak client secret for a service account.

        Records the request on the CRD and returns immediately — the operator does
        the rotation and republishes the credentials to the secret store. Poll the
        client configuration endpoint and wait for `secret_rotation_pending` to clear
        before downloading the new credentials.

        The previous secret stops working as soon as the operator applies this, so
        every consumer has to be handed the new one."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}/rotate-secret",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "client_id": client_id,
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
        return decode_response(response, ServiceAccountCrdConfig)


class ServiceAccountsCrdWithRawResponse:
    """The methods of :class:`ServiceAccountsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ServiceAccountsCrd) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.rotate_secret = to_raw_response_wrapper(resource.rotate_secret)
