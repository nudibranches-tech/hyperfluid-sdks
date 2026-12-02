# this file is @generated
"""Argo cd applications API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ArgocdApplicationDetail,
    ArgocdApplicationListResponse,
    ArgocdLiveDiffResponse,
    ArgocdPauseRequest,
    ArgocdRefreshRequest,
    ArgocdResumeRequest,
    ArgocdSyncRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .argo_cd_applications_revisions import (
    ArgoCdApplicationsRevisions,
    ArgoCdApplicationsRevisionsWithRawResponse,
    AsyncArgoCdApplicationsRevisions,
    AsyncArgoCdApplicationsRevisionsWithRawResponse,
)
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


class AsyncArgoCdApplications(ApiBaseAsync):
    """Argo cd applications API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncArgoCdApplicationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncArgoCdApplicationsWithRawResponse(self)

    @functools.cached_property
    def revisions(self) -> AsyncArgoCdApplicationsRevisions:
        """The revisions API."""
        return AsyncArgoCdApplicationsRevisions(self._cfg, self._httpx_client)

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
    ) -> ArgocdApplicationListResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications",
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
        return decode_response(response, ArgocdApplicationListResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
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
        return decode_response(response, ArgocdApplicationDetail)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        cascade: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`.

        :param cascade: Delete what the application deployed too. Without it, the resources stay and only the Argo CD application goes."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                query_params=serialize_query_params(
                    {
                        "cascade": cascade,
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

    async def retrieve_diff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdLiveDiffResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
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
        return decode_response(response, ArgocdLiveDiffResponse)

    async def pause(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause`.

        :param reason: Why auto-sync is being paused, 1 to 200 characters; shown to everyone who looks at the application."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdPauseRequest(
                        reason=reason,
                    ),
                    ArgocdPauseRequest,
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
        return decode_response(response, ArgocdApplicationDetail)

    async def refresh(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        hard: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh`.

        :param hard: Drop Argo CD's caches for the application first."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdRefreshRequest(
                        hard=hard,
                    ),
                    ArgocdRefreshRequest,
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

    async def resume(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        restore_original_revision: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume`.

        :param restore_original_revision: Also put back the revision Hyperfluid replaced, in the same change. Refused when Hyperfluid holds no revision change on the application, or when the application tracks something Hyperfluid did not write."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdResumeRequest(
                        restore_original_revision=restore_original_revision,
                    ),
                    ArgocdResumeRequest,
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
        return decode_response(response, ArgocdApplicationDetail)

    async def sync(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        prune: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync`.

        :param prune: Delete the resources Git no longer has."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdSyncRequest(
                        prune=prune,
                    ),
                    ArgocdSyncRequest,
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
        return decode_response(response, ArgocdApplicationDetail)


class AsyncArgoCdApplicationsWithRawResponse:
    """The methods of :class:`AsyncArgoCdApplications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncArgoCdApplications) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.retrieve_diff = async_to_raw_response_wrapper(resource.retrieve_diff)
        self.pause = async_to_raw_response_wrapper(resource.pause)
        self.refresh = async_to_raw_response_wrapper(resource.refresh)
        self.resume = async_to_raw_response_wrapper(resource.resume)
        self.sync = async_to_raw_response_wrapper(resource.sync)

    @property
    def revisions(self) -> AsyncArgoCdApplicationsRevisionsWithRawResponse:
        """The revisions API."""
        return AsyncArgoCdApplicationsRevisionsWithRawResponse(self._resource.revisions)


class ArgoCdApplications(ApiBaseSync):
    """Argo cd applications API."""

    @property
    def with_raw_response(self) -> ArgoCdApplicationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ArgoCdApplicationsWithRawResponse(self)

    @functools.cached_property
    def revisions(self) -> ArgoCdApplicationsRevisions:
        """The revisions API."""
        return ArgoCdApplicationsRevisions(self._cfg, self._httpx_client)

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
    ) -> ArgocdApplicationListResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications",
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
        return decode_response(response, ArgocdApplicationListResponse)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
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
        return decode_response(response, ArgocdApplicationDetail)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        cascade: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`.

        :param cascade: Delete what the application deployed too. Without it, the resources stay and only the Argo CD application goes."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                query_params=serialize_query_params(
                    {
                        "cascade": cascade,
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

    def retrieve_diff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdLiveDiffResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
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
        return decode_response(response, ArgocdLiveDiffResponse)

    def pause(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause`.

        :param reason: Why auto-sync is being paused, 1 to 200 characters; shown to everyone who looks at the application."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdPauseRequest(
                        reason=reason,
                    ),
                    ArgocdPauseRequest,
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
        return decode_response(response, ArgocdApplicationDetail)

    def refresh(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        hard: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh`.

        :param hard: Drop Argo CD's caches for the application first."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdRefreshRequest(
                        hard=hard,
                    ),
                    ArgocdRefreshRequest,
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

    def resume(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        restore_original_revision: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume`.

        :param restore_original_revision: Also put back the revision Hyperfluid replaced, in the same change. Refused when Hyperfluid holds no revision change on the application, or when the application tracks something Hyperfluid did not write."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdResumeRequest(
                        restore_original_revision=restore_original_revision,
                    ),
                    ArgocdResumeRequest,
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
        return decode_response(response, ArgocdApplicationDetail)

    def sync(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        prune: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync`.

        :param prune: Delete the resources Git no longer has."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "app": app,
                },
                json_body=to_json_value(
                    ArgocdSyncRequest(
                        prune=prune,
                    ),
                    ArgocdSyncRequest,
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
        return decode_response(response, ArgocdApplicationDetail)


class ArgoCdApplicationsWithRawResponse:
    """The methods of :class:`ArgoCdApplications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ArgoCdApplications) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.retrieve_diff = to_raw_response_wrapper(resource.retrieve_diff)
        self.pause = to_raw_response_wrapper(resource.pause)
        self.refresh = to_raw_response_wrapper(resource.refresh)
        self.resume = to_raw_response_wrapper(resource.resume)
        self.sync = to_raw_response_wrapper(resource.sync)

    @property
    def revisions(self) -> ArgoCdApplicationsRevisionsWithRawResponse:
        """The revisions API."""
        return ArgoCdApplicationsRevisionsWithRawResponse(self._resource.revisions)
