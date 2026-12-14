# this file is @generated
"""Yggdrasil products environments API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ConfirmRequest,
    DeploymentEvent,
    EnvironmentKind,
    EnvironmentView,
    PinRequest,
    SecretEnvironment,
    SetSecretValueRequest,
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


class AsyncYggdrasilProductsEnvironments(ApiBaseAsync):
    """Yggdrasil products environments API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilProductsEnvironmentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilProductsEnvironmentsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        release_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EnvironmentView]:
        """Staging and Production: their harbor, the pinned release and what the live
        app says about it (read with the caller's own container-app rights).

        :param release_id: A Release: adds what pinning it does to each environment."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "release_id": release_id,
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
        return decode_response(response, list[EnvironmentView])

    async def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DeploymentEvent]:
        """Every move of Staging and Production, newest first: the release put there, the one it
        replaced, who moved it, why on a Return, and what the move did to the data."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[DeploymentEvent])

    async def update_secret(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        environment: SecretEnvironment,
        resource_id: str,
        *,
        value: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set the value of a `secret` resource in an environment: Staging's, Production's, or the one
        every Preview of the product shares (draft code never reads a Staging or Production value).
        Yggdrasil makes the Secret Manager entry (`ygg/<product>/<prod|stg|preview>/<resource id>`)
        empty and never writes it afterwards: only this call or the Secret Manager does. The value is
        never returned by any route nor logged. The apps that read it wait until it holds one, then go
        on at their place's next tick. The caller needs the right to pin the environment (the
        Previews': Staging's) and their own Secret Manager rights on the entry."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{environment}/secrets/{resource_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "environment": encode_path_param(
                        "environment", environment, "simple", False
                    ),
                    "resource_id": resource_id,
                },
                json_body=to_json_value(
                    SetSecretValueRequest(
                        value=value,
                    ),
                    SetSecretValueRequest,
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

    async def data_delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        confirm: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
        person of the owner team, with their own delete rights on each). Refused while a final backup
        has not completed. No second person approves it. The caller types `<product slug>/<environment>`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/data/delete",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    ConfirmRequest(
                        confirm=confirm,
                    ),
                    ConfirmRequest,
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
        return decode_response(response, EnvironmentView)

    async def decommission(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        confirm: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
        its databases is asked of the platform, and its databases, buckets and secrets are kept,
        detached, until "Delete data". The caller needs the right to pin the environment and types
        `<product slug>/<environment>`. On an environment already decommissioned, the final backups
        that never started or failed are asked again. A new pin onto it takes its data back."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/decommission",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    ConfirmRequest(
                        confirm=confirm,
                    ),
                    ConfirmRequest,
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
        return decode_response(response, EnvironmentView)

    async def pin(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        release_id: UUID,
        reason: str | None | Unset = UNSET,
        reviewed_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Run a Release in an environment. The caller needs the container-app right
        on the harbor (create) or on the app itself (update). Production also needs
        the release live in Staging and a release review by someone of the technical
        team who wrote none of it. Returning is pinning an earlier release.

        :param reason: Why, in the person's words: asked on a Return, kept in the pin ledger.
        :param reviewed_hash: Production only: the `content_hash` of the release the reviewer read."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/pin",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    PinRequest(
                        reason=reason,
                        release_id=release_id,
                        reviewed_hash=reviewed_hash,
                    ),
                    PinRequest,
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
        return decode_response(response, EnvironmentView)


class AsyncYggdrasilProductsEnvironmentsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilProductsEnvironments`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilProductsEnvironments) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)
        self.update_secret = async_to_raw_response_wrapper(resource.update_secret)
        self.data_delete = async_to_raw_response_wrapper(resource.data_delete)
        self.decommission = async_to_raw_response_wrapper(resource.decommission)
        self.pin = async_to_raw_response_wrapper(resource.pin)


class YggdrasilProductsEnvironments(ApiBaseSync):
    """Yggdrasil products environments API."""

    @property
    def with_raw_response(self) -> YggdrasilProductsEnvironmentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilProductsEnvironmentsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        release_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EnvironmentView]:
        """Staging and Production: their harbor, the pinned release and what the live
        app says about it (read with the caller's own container-app rights).

        :param release_id: A Release: adds what pinning it does to each environment."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "release_id": release_id,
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
        return decode_response(response, list[EnvironmentView])

    def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DeploymentEvent]:
        """Every move of Staging and Production, newest first: the release put there, the one it
        replaced, who moved it, why on a Return, and what the move did to the data."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, list[DeploymentEvent])

    def update_secret(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        environment: SecretEnvironment,
        resource_id: str,
        *,
        value: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set the value of a `secret` resource in an environment: Staging's, Production's, or the one
        every Preview of the product shares (draft code never reads a Staging or Production value).
        Yggdrasil makes the Secret Manager entry (`ygg/<product>/<prod|stg|preview>/<resource id>`)
        empty and never writes it afterwards: only this call or the Secret Manager does. The value is
        never returned by any route nor logged. The apps that read it wait until it holds one, then go
        on at their place's next tick. The caller needs the right to pin the environment (the
        Previews': Staging's) and their own Secret Manager rights on the entry."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{environment}/secrets/{resource_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "environment": encode_path_param(
                        "environment", environment, "simple", False
                    ),
                    "resource_id": resource_id,
                },
                json_body=to_json_value(
                    SetSecretValueRequest(
                        value=value,
                    ),
                    SetSecretValueRequest,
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

    def data_delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        confirm: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
        person of the owner team, with their own delete rights on each). Refused while a final backup
        has not completed. No second person approves it. The caller types `<product slug>/<environment>`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/data/delete",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    ConfirmRequest(
                        confirm=confirm,
                    ),
                    ConfirmRequest,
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
        return decode_response(response, EnvironmentView)

    def decommission(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        confirm: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
        its databases is asked of the platform, and its databases, buckets and secrets are kept,
        detached, until "Delete data". The caller needs the right to pin the environment and types
        `<product slug>/<environment>`. On an environment already decommissioned, the final backups
        that never started or failed are asked again. A new pin onto it takes its data back."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/decommission",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    ConfirmRequest(
                        confirm=confirm,
                    ),
                    ConfirmRequest,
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
        return decode_response(response, EnvironmentView)

    def pin(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        kind: EnvironmentKind,
        *,
        release_id: UUID,
        reason: str | None | Unset = UNSET,
        reviewed_hash: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentView:
        """Run a Release in an environment. The caller needs the container-app right
        on the harbor (create) or on the app itself (update). Production also needs
        the release live in Staging and a release review by someone of the technical
        team who wrote none of it. Returning is pinning an earlier release.

        :param reason: Why, in the person's words: asked on a Return, kept in the pin ledger.
        :param reviewed_hash: Production only: the `content_hash` of the release the reviewer read."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/pin",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                    "kind": encode_path_param("kind", kind, "simple", False),
                },
                json_body=to_json_value(
                    PinRequest(
                        reason=reason,
                        release_id=release_id,
                        reviewed_hash=reviewed_hash,
                    ),
                    PinRequest,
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
        return decode_response(response, EnvironmentView)


class YggdrasilProductsEnvironmentsWithRawResponse:
    """The methods of :class:`YggdrasilProductsEnvironments`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilProductsEnvironments) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_history = to_raw_response_wrapper(resource.list_history)
        self.update_secret = to_raw_response_wrapper(resource.update_secret)
        self.data_delete = to_raw_response_wrapper(resource.data_delete)
        self.decommission = to_raw_response_wrapper(resource.decommission)
        self.pin = to_raw_response_wrapper(resource.pin)
