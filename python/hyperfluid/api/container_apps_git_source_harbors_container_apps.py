# this file is @generated
"""Container apps git source harbors container apps API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    GitImageSource,
    GitProvider,
    GitProviderLiteral,
    LinkForgejoCredentialRequest,
    LinkForgejoCredentialResponse,
    PreviewImageSourceRequest,
    PreviewImageSourceResponse,
    TestGitCredentialRequest,
    TestGitCredentialResponse,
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
        GitImageSourceParam,
    )


class AsyncContainerAppsGitSourceHarborsContainerApps(ApiBaseAsync):
    """Container apps git source harbors container apps API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse(self)

    async def image_source_forgejo_credential(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkForgejoCredentialResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential`.

        :param name: Name of the Git Credential secret to keep the token in. Absent: `<environment>/git/forgejo-<your Forgejo login>`. An existing Git Credential of that name gets the new token."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LinkForgejoCredentialRequest(
                        name=name,
                    ),
                    LinkForgejoCredentialRequest,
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
        return decode_response(response, LinkForgejoCredentialResponse)

    async def preview_image_source(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source: GitImageSource | GitImageSourceParam,
        app_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PreviewImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview`.

        :param app_name: Name of the app being created: the container key when `source.container` is not set."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PreviewImageSourceRequest(
                        app_name=app_name,
                        source=source,
                    ),
                    PreviewImageSourceRequest,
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
        return decode_response(response, PreviewImageSourceResponse)

    async def test_git_credential(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        credential: str,
        provider: GitProvider | GitProviderLiteral,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestGitCredentialResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential`.

        :param base_url: The instance, as the source would name it. Absent means the provider's public instance, or the environment's own Forgejo.
        :param credential: Name of the Git Credential secret."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestGitCredentialRequest(
                        base_url=base_url,
                        credential=credential,
                        provider=provider,
                    ),
                    TestGitCredentialRequest,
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
        return decode_response(response, TestGitCredentialResponse)


class AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
    """The methods of :class:`AsyncContainerAppsGitSourceHarborsContainerApps`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: AsyncContainerAppsGitSourceHarborsContainerApps
    ) -> None:
        self.image_source_forgejo_credential = async_to_raw_response_wrapper(
            resource.image_source_forgejo_credential
        )
        self.preview_image_source = async_to_raw_response_wrapper(
            resource.preview_image_source
        )
        self.test_git_credential = async_to_raw_response_wrapper(
            resource.test_git_credential
        )


class ContainerAppsGitSourceHarborsContainerApps(ApiBaseSync):
    """Container apps git source harbors container apps API."""

    @property
    def with_raw_response(
        self,
    ) -> ContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsGitSourceHarborsContainerAppsWithRawResponse(self)

    def image_source_forgejo_credential(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkForgejoCredentialResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential`.

        :param name: Name of the Git Credential secret to keep the token in. Absent: `<environment>/git/forgejo-<your Forgejo login>`. An existing Git Credential of that name gets the new token."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LinkForgejoCredentialRequest(
                        name=name,
                    ),
                    LinkForgejoCredentialRequest,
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
        return decode_response(response, LinkForgejoCredentialResponse)

    def preview_image_source(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        source: GitImageSource | GitImageSourceParam,
        app_name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PreviewImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview`.

        :param app_name: Name of the app being created: the container key when `source.container` is not set."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PreviewImageSourceRequest(
                        app_name=app_name,
                        source=source,
                    ),
                    PreviewImageSourceRequest,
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
        return decode_response(response, PreviewImageSourceResponse)

    def test_git_credential(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        credential: str,
        provider: GitProvider | GitProviderLiteral,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestGitCredentialResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential`.

        :param base_url: The instance, as the source would name it. Absent means the provider's public instance, or the environment's own Forgejo.
        :param credential: Name of the Git Credential secret."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestGitCredentialRequest(
                        base_url=base_url,
                        credential=credential,
                        provider=provider,
                    ),
                    TestGitCredentialRequest,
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
        return decode_response(response, TestGitCredentialResponse)


class ContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
    """The methods of :class:`ContainerAppsGitSourceHarborsContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerAppsGitSourceHarborsContainerApps) -> None:
        self.image_source_forgejo_credential = to_raw_response_wrapper(
            resource.image_source_forgejo_credential
        )
        self.preview_image_source = to_raw_response_wrapper(
            resource.preview_image_source
        )
        self.test_git_credential = to_raw_response_wrapper(resource.test_git_credential)
