# this file is @generated
"""Access requests API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ServiceAccountAccess,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .access_requests_access import (
    AccessRequestsAccess,
    AccessRequestsAccessWithRawResponse,
    AsyncAccessRequestsAccess,
    AsyncAccessRequestsAccessWithRawResponse,
)
from .access_requests_approval_rules import (
    AccessRequestsApprovalRules,
    AccessRequestsApprovalRulesWithRawResponse,
    AsyncAccessRequestsApprovalRules,
    AsyncAccessRequestsApprovalRulesWithRawResponse,
)
from .access_requests_requests import (
    AccessRequestsRequests,
    AccessRequestsRequestsWithRawResponse,
    AsyncAccessRequestsRequests,
    AsyncAccessRequestsRequestsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncAccessRequests(ApiBaseAsync):
    """Access requests API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccessRequestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsWithRawResponse(self)

    @functools.cached_property
    def access(self) -> AsyncAccessRequestsAccess:
        """The access API."""
        return AsyncAccessRequestsAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def approval_rules(self) -> AsyncAccessRequestsApprovalRules:
        """The approval rules API."""
        return AsyncAccessRequestsApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def requests(self) -> AsyncAccessRequestsRequests:
        """The requests API."""
        return AsyncAccessRequestsRequests(self._cfg, self._httpx_client)

    async def list_organization_service_account_access(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAccess:
        """The access of a service account and who can act as it.

        For a holder of `grant:read`: every line, and the members who hold
        `service_account:manage_credentials` or `service_account:update` on the
        account. An account of another organization answers 404."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/access",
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
        return decode_response(response, ServiceAccountAccess)


class AsyncAccessRequestsWithRawResponse:
    """The methods of :class:`AsyncAccessRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequests) -> None:
        self._resource = resource
        self.list_organization_service_account_access = async_to_raw_response_wrapper(
            resource.list_organization_service_account_access
        )

    @property
    def access(self) -> AsyncAccessRequestsAccessWithRawResponse:
        """The access API."""
        return AsyncAccessRequestsAccessWithRawResponse(self._resource.access)

    @property
    def approval_rules(self) -> AsyncAccessRequestsApprovalRulesWithRawResponse:
        """The approval rules API."""
        return AsyncAccessRequestsApprovalRulesWithRawResponse(
            self._resource.approval_rules
        )

    @property
    def requests(self) -> AsyncAccessRequestsRequestsWithRawResponse:
        """The requests API."""
        return AsyncAccessRequestsRequestsWithRawResponse(self._resource.requests)


class AccessRequests(ApiBaseSync):
    """Access requests API."""

    @property
    def with_raw_response(self) -> AccessRequestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccessRequestsWithRawResponse(self)

    @functools.cached_property
    def access(self) -> AccessRequestsAccess:
        """The access API."""
        return AccessRequestsAccess(self._cfg, self._httpx_client)

    @functools.cached_property
    def approval_rules(self) -> AccessRequestsApprovalRules:
        """The approval rules API."""
        return AccessRequestsApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def requests(self) -> AccessRequestsRequests:
        """The requests API."""
        return AccessRequestsRequests(self._cfg, self._httpx_client)

    def list_organization_service_account_access(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAccess:
        """The access of a service account and who can act as it.

        For a holder of `grant:read`: every line, and the members who hold
        `service_account:manage_credentials` or `service_account:update` on the
        account. An account of another organization answers 404."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/access",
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
        return decode_response(response, ServiceAccountAccess)


class AccessRequestsWithRawResponse:
    """The methods of :class:`AccessRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequests) -> None:
        self._resource = resource
        self.list_organization_service_account_access = to_raw_response_wrapper(
            resource.list_organization_service_account_access
        )

    @property
    def access(self) -> AccessRequestsAccessWithRawResponse:
        """The access API."""
        return AccessRequestsAccessWithRawResponse(self._resource.access)

    @property
    def approval_rules(self) -> AccessRequestsApprovalRulesWithRawResponse:
        """The approval rules API."""
        return AccessRequestsApprovalRulesWithRawResponse(self._resource.approval_rules)

    @property
    def requests(self) -> AccessRequestsRequestsWithRawResponse:
        """The requests API."""
        return AccessRequestsRequestsWithRawResponse(self._resource.requests)
