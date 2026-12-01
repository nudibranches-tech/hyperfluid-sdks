# this file is @generated
"""Access requests API."""

from __future__ import annotations

import functools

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
)


class AsyncAccessRequests(ApiBaseAsync):
    """Access requests API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccessRequestsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsWithRawResponse(self)

    @functools.cached_property
    def approval_rules(self) -> AsyncAccessRequestsApprovalRules:
        """The approval rules API."""
        return AsyncAccessRequestsApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def requests(self) -> AsyncAccessRequestsRequests:
        """The requests API."""
        return AsyncAccessRequestsRequests(self._cfg, self._httpx_client)


class AsyncAccessRequestsWithRawResponse:
    """The methods of :class:`AsyncAccessRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequests) -> None:
        self._resource = resource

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
    def approval_rules(self) -> AccessRequestsApprovalRules:
        """The approval rules API."""
        return AccessRequestsApprovalRules(self._cfg, self._httpx_client)

    @functools.cached_property
    def requests(self) -> AccessRequestsRequests:
        """The requests API."""
        return AccessRequestsRequests(self._cfg, self._httpx_client)


class AccessRequestsWithRawResponse:
    """The methods of :class:`AccessRequests`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequests) -> None:
        self._resource = resource

    @property
    def approval_rules(self) -> AccessRequestsApprovalRulesWithRawResponse:
        """The approval rules API."""
        return AccessRequestsApprovalRulesWithRawResponse(self._resource.approval_rules)

    @property
    def requests(self) -> AccessRequestsRequestsWithRawResponse:
        """The requests API."""
        return AccessRequestsRequestsWithRawResponse(self._resource.requests)
