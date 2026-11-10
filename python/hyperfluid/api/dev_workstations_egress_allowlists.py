# this file is @generated
"""Dev workstations egress allowlists API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateOrUpdateEgressAllowlistRequest,
    EgressAllowlistResponse,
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
        CreateOrUpdateEgressAllowlistRequestParam,
    )


class AsyncDevWorkstationsEgressAllowlists(ApiBaseAsync):
    """Dev workstations egress allowlists API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsEgressAllowlistsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsEgressAllowlistsWithRawResponse(self)

    async def list_dev_harbor_egress_allowlists(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[EgressAllowlistResponse]:
        """List every `EgressAllowlist` in a harbor's workstation namespace."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists",
                path_params={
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
        return decode_response(response, list[EgressAllowlistResponse])

    async def create_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        *,
        fqdns: list[str],
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Create a new `EgressAllowlist` in a harbor's workstation namespace.

        :param fqdns: FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS` entries, each validated by `egress_rules::validate_fqdn`.
        :param name: Desired CRD name (must be a DNS-1123 label). When absent on create, the server derives a slug from `display_name`. Ignored on update — the path `{name}` is authoritative."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateOrUpdateEgressAllowlistRequest(
                        description=description,
                        display_name=display_name,
                        fqdns=fqdns,
                        name=name,
                    ),
                    CreateOrUpdateEgressAllowlistRequest,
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
        return decode_response(response, EgressAllowlistResponse)

    async def retrieve_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Get a single `EgressAllowlist` by name."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, EgressAllowlistResponse)

    async def update_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        body: CreateOrUpdateEgressAllowlistRequest
        | CreateOrUpdateEgressAllowlistRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Replace an existing `EgressAllowlist`'s `display_name`/`description`/`fqdns`.
        The name (`{name}` path segment) is immutable."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(body, CreateOrUpdateEgressAllowlistRequest),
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
        return decode_response(response, EgressAllowlistResponse)

    async def delete_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete an `EgressAllowlist` by name. Not idempotent: 404 if it does not
        exist (unlike most CRD deletes in this module) so a caller removing a
        workstation's reference can distinguish "already gone" from a typo.

        Refuses (409) when a `DevWorkstation` or `ForgejoRunner` still references
        this name: deleting it out from under them used to be silent — the CR kept
        the dangling name, the operator narrowed the egress policy without
        telling anyone, and PATCHing the workload to fix it hit the very
        existence check this delete should have applied. The 409 body's `fields`
        names every still-referencing resource as `"workstation:<name>"` /
        `"runner:<name>"`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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


class AsyncDevWorkstationsEgressAllowlistsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsEgressAllowlists`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsEgressAllowlists) -> None:
        self.list_dev_harbor_egress_allowlists = async_to_raw_response_wrapper(
            resource.list_dev_harbor_egress_allowlists
        )
        self.create_dev_harbor_egress_allowlist = async_to_raw_response_wrapper(
            resource.create_dev_harbor_egress_allowlist
        )
        self.retrieve_dev_harbor_egress_allowlist = async_to_raw_response_wrapper(
            resource.retrieve_dev_harbor_egress_allowlist
        )
        self.update_dev_harbor_egress_allowlist = async_to_raw_response_wrapper(
            resource.update_dev_harbor_egress_allowlist
        )
        self.delete_dev_harbor_egress_allowlist = async_to_raw_response_wrapper(
            resource.delete_dev_harbor_egress_allowlist
        )


class DevWorkstationsEgressAllowlists(ApiBaseSync):
    """Dev workstations egress allowlists API."""

    @property
    def with_raw_response(self) -> DevWorkstationsEgressAllowlistsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsEgressAllowlistsWithRawResponse(self)

    def list_dev_harbor_egress_allowlists(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[EgressAllowlistResponse]:
        """List every `EgressAllowlist` in a harbor's workstation namespace."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists",
                path_params={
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
        return decode_response(response, list[EgressAllowlistResponse])

    def create_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        *,
        fqdns: list[str],
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Create a new `EgressAllowlist` in a harbor's workstation namespace.

        :param fqdns: FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS` entries, each validated by `egress_rules::validate_fqdn`.
        :param name: Desired CRD name (must be a DNS-1123 label). When absent on create, the server derives a slug from `display_name`. Ignored on update — the path `{name}` is authoritative."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateOrUpdateEgressAllowlistRequest(
                        description=description,
                        display_name=display_name,
                        fqdns=fqdns,
                        name=name,
                    ),
                    CreateOrUpdateEgressAllowlistRequest,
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
        return decode_response(response, EgressAllowlistResponse)

    def retrieve_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Get a single `EgressAllowlist` by name."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, EgressAllowlistResponse)

    def update_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        body: CreateOrUpdateEgressAllowlistRequest
        | CreateOrUpdateEgressAllowlistRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressAllowlistResponse:
        """Replace an existing `EgressAllowlist`'s `display_name`/`description`/`fqdns`.
        The name (`{name}` path segment) is immutable."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(body, CreateOrUpdateEgressAllowlistRequest),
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
        return decode_response(response, EgressAllowlistResponse)

    def delete_dev_harbor_egress_allowlist(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete an `EgressAllowlist` by name. Not idempotent: 404 if it does not
        exist (unlike most CRD deletes in this module) so a caller removing a
        workstation's reference can distinguish "already gone" from a typo.

        Refuses (409) when a `DevWorkstation` or `ForgejoRunner` still references
        this name: deleting it out from under them used to be silent — the CR kept
        the dangling name, the operator narrowed the egress policy without
        telling anyone, and PATCHing the workload to fix it hit the very
        existence check this delete should have applied. The 409 body's `fields`
        names every still-referencing resource as `"workstation:<name>"` /
        `"runner:<name>"`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/egress-allowlists/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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


class DevWorkstationsEgressAllowlistsWithRawResponse:
    """The methods of :class:`DevWorkstationsEgressAllowlists`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsEgressAllowlists) -> None:
        self.list_dev_harbor_egress_allowlists = to_raw_response_wrapper(
            resource.list_dev_harbor_egress_allowlists
        )
        self.create_dev_harbor_egress_allowlist = to_raw_response_wrapper(
            resource.create_dev_harbor_egress_allowlist
        )
        self.retrieve_dev_harbor_egress_allowlist = to_raw_response_wrapper(
            resource.retrieve_dev_harbor_egress_allowlist
        )
        self.update_dev_harbor_egress_allowlist = to_raw_response_wrapper(
            resource.update_dev_harbor_egress_allowlist
        )
        self.delete_dev_harbor_egress_allowlist = to_raw_response_wrapper(
            resource.delete_dev_harbor_egress_allowlist
        )
