# this file is @generated
"""Argo cd connection API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ArgocdConnectionResponse,
    ArgocdConnectionTestResponse,
    PutArgocdConnectionRequest,
    TestArgocdConnectionRequest,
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


class AsyncArgoCdConnection(ApiBaseAsync):
    """Argo cd connection API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncArgoCdConnectionWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncArgoCdConnectionWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionResponse:
        """`GET /api/v1/organizations/{organization_id}/argocd/connection`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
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
        return decode_response(response, ArgocdConnectionResponse)

    async def update(
        self,
        organization_id: UUID,
        *,
        project: str,
        url: str,
        ca_pem: str | None | Unset = UNSET,
        destination_server: str | None | Unset = UNSET,
        token: str | None | Unset = UNSET,
        abandon_open_records: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionResponse:
        """`PUT /api/v1/organizations/{organization_id}/argocd/connection`.

        :param ca_pem: PEM certificates added to the roots the console trusts for this Argo CD (at most 16 KiB). Omitted: the stored CA is kept while the address is unchanged; an empty string removes it.
        :param destination_server: The cluster the applications deploy to, as Argo CD names it (a server URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`.
        :param project: The AppProject the token is scoped to.
        :param token: The project role token. Omitted: the stored token is kept.
        :param url: `https://host[:port][/rootpath]`, a DNS name.
        :param abandon_open_records: Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD being left. Without it, they block the change."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "abandon_open_records": abandon_open_records,
                    },
                ),
                json_body=to_json_value(
                    PutArgocdConnectionRequest(
                        ca_pem=ca_pem,
                        destination_server=destination_server,
                        project=project,
                        token=token,
                        url=url,
                    ),
                    PutArgocdConnectionRequest,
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
        return decode_response(response, ArgocdConnectionResponse)

    async def delete(
        self,
        organization_id: UUID,
        *,
        abandon_open_records: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/argocd/connection`.

        :param abandon_open_records: Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD being left. Without it, they block the change."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "abandon_open_records": abandon_open_records,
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

    async def test(
        self,
        organization_id: UUID,
        *,
        ca_pem: str | None | Unset = UNSET,
        destination_server: str | None | Unset = UNSET,
        project: str | None | Unset = UNSET,
        token: str | None | Unset = UNSET,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionTestResponse:
        """`POST /api/v1/organizations/{organization_id}/argocd/connection/test`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/argocd/connection/test",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestArgocdConnectionRequest(
                        ca_pem=ca_pem,
                        destination_server=destination_server,
                        project=project,
                        token=token,
                        url=url,
                    ),
                    TestArgocdConnectionRequest,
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
        return decode_response(response, ArgocdConnectionTestResponse)


class AsyncArgoCdConnectionWithRawResponse:
    """The methods of :class:`AsyncArgoCdConnection`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncArgoCdConnection) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.test = async_to_raw_response_wrapper(resource.test)


class ArgoCdConnection(ApiBaseSync):
    """Argo cd connection API."""

    @property
    def with_raw_response(self) -> ArgoCdConnectionWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ArgoCdConnectionWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionResponse:
        """`GET /api/v1/organizations/{organization_id}/argocd/connection`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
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
        return decode_response(response, ArgocdConnectionResponse)

    def update(
        self,
        organization_id: UUID,
        *,
        project: str,
        url: str,
        ca_pem: str | None | Unset = UNSET,
        destination_server: str | None | Unset = UNSET,
        token: str | None | Unset = UNSET,
        abandon_open_records: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionResponse:
        """`PUT /api/v1/organizations/{organization_id}/argocd/connection`.

        :param ca_pem: PEM certificates added to the roots the console trusts for this Argo CD (at most 16 KiB). Omitted: the stored CA is kept while the address is unchanged; an empty string removes it.
        :param destination_server: The cluster the applications deploy to, as Argo CD names it (a server URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`.
        :param project: The AppProject the token is scoped to.
        :param token: The project role token. Omitted: the stored token is kept.
        :param url: `https://host[:port][/rootpath]`, a DNS name.
        :param abandon_open_records: Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD being left. Without it, they block the change."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "abandon_open_records": abandon_open_records,
                    },
                ),
                json_body=to_json_value(
                    PutArgocdConnectionRequest(
                        ca_pem=ca_pem,
                        destination_server=destination_server,
                        project=project,
                        token=token,
                        url=url,
                    ),
                    PutArgocdConnectionRequest,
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
        return decode_response(response, ArgocdConnectionResponse)

    def delete(
        self,
        organization_id: UUID,
        *,
        abandon_open_records: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/argocd/connection`.

        :param abandon_open_records: Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD being left. Without it, they block the change."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/argocd/connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "abandon_open_records": abandon_open_records,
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

    def test(
        self,
        organization_id: UUID,
        *,
        ca_pem: str | None | Unset = UNSET,
        destination_server: str | None | Unset = UNSET,
        project: str | None | Unset = UNSET,
        token: str | None | Unset = UNSET,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArgocdConnectionTestResponse:
        """`POST /api/v1/organizations/{organization_id}/argocd/connection/test`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/argocd/connection/test",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestArgocdConnectionRequest(
                        ca_pem=ca_pem,
                        destination_server=destination_server,
                        project=project,
                        token=token,
                        url=url,
                    ),
                    TestArgocdConnectionRequest,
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
        return decode_response(response, ArgocdConnectionTestResponse)


class ArgoCdConnectionWithRawResponse:
    """The methods of :class:`ArgoCdConnection`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ArgoCdConnection) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.test = to_raw_response_wrapper(resource.test)
