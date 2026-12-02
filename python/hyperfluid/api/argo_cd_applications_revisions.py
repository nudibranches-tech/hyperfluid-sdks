# this file is @generated
"""Argo cd applications revisions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ArgocdApplicationDetail,
    ArgocdChangeRevisionRequest,
    ArgocdRevisionOptionsResponse,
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


class AsyncArgoCdApplicationsRevisions(ApiBaseAsync):
    """Argo cd applications revisions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncArgoCdApplicationsRevisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncArgoCdApplicationsRevisionsWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        revision: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision`.

        :param revision: A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only as `refs/heads/` or `refs/tags/`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision",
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
                    ArgocdChangeRevisionRequest(
                        revision=revision,
                    ),
                    ArgocdChangeRevisionRequest,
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

    async def list(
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
    ) -> ArgocdRevisionOptionsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions",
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
        return decode_response(response, ArgocdRevisionOptionsResponse)


class AsyncArgoCdApplicationsRevisionsWithRawResponse:
    """The methods of :class:`AsyncArgoCdApplicationsRevisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncArgoCdApplicationsRevisions) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list = async_to_raw_response_wrapper(resource.list)


class ArgoCdApplicationsRevisions(ApiBaseSync):
    """Argo cd applications revisions API."""

    @property
    def with_raw_response(self) -> ArgoCdApplicationsRevisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ArgoCdApplicationsRevisionsWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        app: str,
        *,
        revision: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdApplicationDetail:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision`.

        :param revision: A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only as `refs/heads/` or `refs/tags/`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision",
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
                    ArgocdChangeRevisionRequest(
                        revision=revision,
                    ),
                    ArgocdChangeRevisionRequest,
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

    def list(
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
    ) -> ArgocdRevisionOptionsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions",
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
        return decode_response(response, ArgocdRevisionOptionsResponse)


class ArgoCdApplicationsRevisionsWithRawResponse:
    """The methods of :class:`ArgoCdApplicationsRevisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ArgoCdApplicationsRevisions) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.list = to_raw_response_wrapper(resource.list)
