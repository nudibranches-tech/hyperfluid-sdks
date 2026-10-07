# this file is @generated
"""Service accounts API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AddServiceAccountAttributeRequest,
    CreateServiceAccountCrdRequestBody,
    DownloadServiceAccountResponse,
    ListServiceAccountsResponseData,
    ServiceAccount,
    ServiceAccountAttributesResponse,
    ServiceAccountCrdConfig,
    SetServiceAccountAttributesRequest,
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
    serialize_query_params,
)


class AsyncServiceAccounts(ApiBaseAsync):
    """Service accounts API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncServiceAccountsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncServiceAccountsWithRawResponse(self)

    async def create_crd(
        self,
        organization_id: UUID,
        *,
        client_id: str,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        public_client: bool | None | Unset = UNSET,
        redirect_uris: builtins.list[str] | None | Unset = UNSET,
        web_origins: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccount:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/crd`."""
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

    async def retrieve_crd(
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

    async def update_crd(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        enabled: bool,
        public_client: bool,
        redirect_uris: builtins.list[str],
        web_origins: builtins.list[str],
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

    async def delete_crd(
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

    async def rotate_secret_crd(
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

    async def list_attributes(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAttributesResponse:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, ServiceAccountAttributesResponse)

    async def update_attributes(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attributes: Attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`"""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountAttributesRequest(
                        attributes=attributes,
                    ),
                    SetServiceAccountAttributesRequest,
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

    async def create_attribute(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attribute: Attribute in `namespace::value` format, e.g. `region::occitanie`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddServiceAccountAttributeRequest(
                        attribute=attribute,
                    ),
                    AddServiceAccountAttributeRequest,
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

    async def delete_attribute(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "attribute": attribute,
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

    async def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListServiceAccountsResponseData:
        """`GET /api/v1/orgs/{organization_id}/service-accounts`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, ListServiceAccountsResponseData)

    async def download(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadServiceAccountResponse:
        """`GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, DownloadServiceAccountResponse)


class AsyncServiceAccountsWithRawResponse:
    """The methods of :class:`AsyncServiceAccounts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncServiceAccounts) -> None:
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.rotate_secret_crd = async_to_raw_response_wrapper(
            resource.rotate_secret_crd
        )
        self.list_attributes = async_to_raw_response_wrapper(resource.list_attributes)
        self.update_attributes = async_to_raw_response_wrapper(
            resource.update_attributes
        )
        self.create_attribute = async_to_raw_response_wrapper(resource.create_attribute)
        self.delete_attribute = async_to_raw_response_wrapper(resource.delete_attribute)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.download = async_to_raw_response_wrapper(resource.download)


class ServiceAccounts(ApiBaseSync):
    """Service accounts API."""

    @property
    def with_raw_response(self) -> ServiceAccountsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ServiceAccountsWithRawResponse(self)

    def create_crd(
        self,
        organization_id: UUID,
        *,
        client_id: str,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        public_client: bool | None | Unset = UNSET,
        redirect_uris: builtins.list[str] | None | Unset = UNSET,
        web_origins: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccount:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/crd`."""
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

    def retrieve_crd(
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

    def update_crd(
        self,
        organization_id: UUID,
        client_id: str,
        *,
        enabled: bool,
        public_client: bool,
        redirect_uris: builtins.list[str],
        web_origins: builtins.list[str],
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

    def delete_crd(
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

    def rotate_secret_crd(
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

    def list_attributes(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAttributesResponse:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, ServiceAccountAttributesResponse)

    def update_attributes(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attributes: Attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`"""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountAttributesRequest(
                        attributes=attributes,
                    ),
                    SetServiceAccountAttributesRequest,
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

    def create_attribute(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attribute: Attribute in `namespace::value` format, e.g. `region::occitanie`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddServiceAccountAttributeRequest(
                        attribute=attribute,
                    ),
                    AddServiceAccountAttributeRequest,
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

    def delete_attribute(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "attribute": attribute,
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

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListServiceAccountsResponseData:
        """`GET /api/v1/orgs/{organization_id}/service-accounts`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, ListServiceAccountsResponseData)

    def download(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadServiceAccountResponse:
        """`GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, DownloadServiceAccountResponse)


class ServiceAccountsWithRawResponse:
    """The methods of :class:`ServiceAccounts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ServiceAccounts) -> None:
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.rotate_secret_crd = to_raw_response_wrapper(resource.rotate_secret_crd)
        self.list_attributes = to_raw_response_wrapper(resource.list_attributes)
        self.update_attributes = to_raw_response_wrapper(resource.update_attributes)
        self.create_attribute = to_raw_response_wrapper(resource.create_attribute)
        self.delete_attribute = to_raw_response_wrapper(resource.delete_attribute)
        self.list = to_raw_response_wrapper(resource.list)
        self.download = to_raw_response_wrapper(resource.download)
