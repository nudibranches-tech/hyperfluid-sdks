# this file is @generated
"""Helm conversion settings API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HelmConversionInferenceKeyKind,
    HelmConversionInferenceKeyKindLiteral,
    HelmConversionSettingsResponse,
    UpdateHelmConversionSettingsRequest,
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


class AsyncHelmConversionSettings(ApiBaseAsync):
    """Helm conversion settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHelmConversionSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHelmConversionSettingsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, HelmConversionSettingsResponse)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        inference_key_kind: HelmConversionInferenceKeyKind
        | HelmConversionInferenceKeyKindLiteral
        | None
        | Unset = UNSET,
        inference_key_secret_id: UUID | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`.

        :param inference_key_secret_id: An organization-scoped plaintext secret holding the environment's key for the engine's provider. Absent for a Hyperfluid model.
        :param model: The model runs use; absent: the platform default for an OpenRouter key. For a Hyperfluid model, the gateway model's reference (`sapience:shared/<name>` or `sapience:flavor/<name>`), required."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateHelmConversionSettingsRequest(
                        inference_key_kind=inference_key_kind,
                        inference_key_secret_id=inference_key_secret_id,
                        model=model,
                    ),
                    UpdateHelmConversionSettingsRequest,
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
        return decode_response(response, HelmConversionSettingsResponse)


class AsyncHelmConversionSettingsWithRawResponse:
    """The methods of :class:`AsyncHelmConversionSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHelmConversionSettings) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class HelmConversionSettings(ApiBaseSync):
    """Helm conversion settings API."""

    @property
    def with_raw_response(self) -> HelmConversionSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HelmConversionSettingsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, HelmConversionSettingsResponse)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        inference_key_kind: HelmConversionInferenceKeyKind
        | HelmConversionInferenceKeyKindLiteral
        | None
        | Unset = UNSET,
        inference_key_secret_id: UUID | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`.

        :param inference_key_secret_id: An organization-scoped plaintext secret holding the environment's key for the engine's provider. Absent for a Hyperfluid model.
        :param model: The model runs use; absent: the platform default for an OpenRouter key. For a Hyperfluid model, the gateway model's reference (`sapience:shared/<name>` or `sapience:flavor/<name>`), required."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateHelmConversionSettingsRequest(
                        inference_key_kind=inference_key_kind,
                        inference_key_secret_id=inference_key_secret_id,
                        model=model,
                    ),
                    UpdateHelmConversionSettingsRequest,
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
        return decode_response(response, HelmConversionSettingsResponse)


class HelmConversionSettingsWithRawResponse:
    """The methods of :class:`HelmConversionSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HelmConversionSettings) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
