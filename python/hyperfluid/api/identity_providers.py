# this file is @generated
"""Identity providers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateIdentityProviderRequest,
    IdentityProvider,
    IdentityProviderKind,
    IdentityProviderKindLiteral,
    IdentityProviderList,
    ImportSamlMetadataRequest,
    SamlMetadata,
    SamlSettings,
    UpdateIdentityProviderRequest,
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
        SamlSettingsParam,
    )


class AsyncIdentityProviders(ApiBaseAsync):
    """Identity providers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIdentityProvidersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIdentityProvidersWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProviderList:
        """`GET /api/v1/organizations/{organization_id}/identity-providers`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/identity-providers",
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
        return decode_response(response, IdentityProviderList)

    async def create(
        self,
        organization_id: UUID,
        *,
        alias: str,
        display_name: str,
        kind: IdentityProviderKind | IdentityProviderKindLiteral,
        client_id: str | None | Unset = UNSET,
        client_secret: str | None | Unset = UNSET,
        enabled: bool | None = None,
        oidc_base_url: str | None | Unset = UNSET,
        saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`POST /api/v1/organizations/{organization_id}/identity-providers`.

        :param client_id: Required for `github`, `google` and `oidc`; must be absent for `saml`.
        :param client_secret: Required for `github`, `google` and `oidc`; pushed to Keycloak and never stored console-side. Must be absent for `saml`.
        :param oidc_base_url: Required when `kind` is `oidc`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/identity-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateIdentityProviderRequest(
                        alias=alias,
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        enabled=enabled,
                        kind=kind,
                        oidc_base_url=oidc_base_url,
                        saml=saml,
                    ),
                    CreateIdentityProviderRequest,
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
        return decode_response(response, IdentityProvider)

    async def saml_metadata(
        self,
        organization_id: UUID,
        *,
        metadata_xml: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SamlMetadata:
        """`POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`.

        :param metadata_xml: The provider's SAML metadata document (an `EntityDescriptor`), e.g. the "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/identity-providers/saml-metadata",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ImportSamlMetadataRequest(
                        metadata_xml=metadata_xml,
                    ),
                    ImportSamlMetadataRequest,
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
        return decode_response(response, SamlMetadata)

    async def retrieve(
        self,
        organization_id: UUID,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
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
        return decode_response(response, IdentityProvider)

    async def update(
        self,
        organization_id: UUID,
        alias: str,
        *,
        display_name: str,
        client_id: str | None | Unset = UNSET,
        client_secret: str | None | Unset = UNSET,
        enabled: bool | None = None,
        oidc_base_url: str | None | Unset = UNSET,
        saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}`.

        :param client_id: Required for `github`, `google` and `oidc`; must be absent for `saml`.
        :param client_secret: Optional on update — when omitted or empty, the secret already stored in Keycloak is left untouched."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
                },
                json_body=to_json_value(
                    UpdateIdentityProviderRequest(
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        enabled=enabled,
                        oidc_base_url=oidc_base_url,
                        saml=saml,
                    ),
                    UpdateIdentityProviderRequest,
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
        return decode_response(response, IdentityProvider)

    async def delete(
        self,
        organization_id: UUID,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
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


class AsyncIdentityProvidersWithRawResponse:
    """The methods of :class:`AsyncIdentityProviders`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIdentityProviders) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.saml_metadata = async_to_raw_response_wrapper(resource.saml_metadata)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class IdentityProviders(ApiBaseSync):
    """Identity providers API."""

    @property
    def with_raw_response(self) -> IdentityProvidersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IdentityProvidersWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProviderList:
        """`GET /api/v1/organizations/{organization_id}/identity-providers`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/identity-providers",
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
        return decode_response(response, IdentityProviderList)

    def create(
        self,
        organization_id: UUID,
        *,
        alias: str,
        display_name: str,
        kind: IdentityProviderKind | IdentityProviderKindLiteral,
        client_id: str | None | Unset = UNSET,
        client_secret: str | None | Unset = UNSET,
        enabled: bool | None = None,
        oidc_base_url: str | None | Unset = UNSET,
        saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`POST /api/v1/organizations/{organization_id}/identity-providers`.

        :param client_id: Required for `github`, `google` and `oidc`; must be absent for `saml`.
        :param client_secret: Required for `github`, `google` and `oidc`; pushed to Keycloak and never stored console-side. Must be absent for `saml`.
        :param oidc_base_url: Required when `kind` is `oidc`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/identity-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateIdentityProviderRequest(
                        alias=alias,
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        enabled=enabled,
                        kind=kind,
                        oidc_base_url=oidc_base_url,
                        saml=saml,
                    ),
                    CreateIdentityProviderRequest,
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
        return decode_response(response, IdentityProvider)

    def saml_metadata(
        self,
        organization_id: UUID,
        *,
        metadata_xml: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SamlMetadata:
        """`POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`.

        :param metadata_xml: The provider's SAML metadata document (an `EntityDescriptor`), e.g. the "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/identity-providers/saml-metadata",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ImportSamlMetadataRequest(
                        metadata_xml=metadata_xml,
                    ),
                    ImportSamlMetadataRequest,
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
        return decode_response(response, SamlMetadata)

    def retrieve(
        self,
        organization_id: UUID,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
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
        return decode_response(response, IdentityProvider)

    def update(
        self,
        organization_id: UUID,
        alias: str,
        *,
        display_name: str,
        client_id: str | None | Unset = UNSET,
        client_secret: str | None | Unset = UNSET,
        enabled: bool | None = None,
        oidc_base_url: str | None | Unset = UNSET,
        saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityProvider:
        """`PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}`.

        :param client_id: Required for `github`, `google` and `oidc`; must be absent for `saml`.
        :param client_secret: Optional on update — when omitted or empty, the secret already stored in Keycloak is left untouched."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
                },
                json_body=to_json_value(
                    UpdateIdentityProviderRequest(
                        client_id=client_id,
                        client_secret=client_secret,
                        display_name=display_name,
                        enabled=enabled,
                        oidc_base_url=oidc_base_url,
                        saml=saml,
                    ),
                    UpdateIdentityProviderRequest,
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
        return decode_response(response, IdentityProvider)

    def delete(
        self,
        organization_id: UUID,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/identity-providers/{alias}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "alias": alias,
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


class IdentityProvidersWithRawResponse:
    """The methods of :class:`IdentityProviders`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IdentityProviders) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.saml_metadata = to_raw_response_wrapper(resource.saml_metadata)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
