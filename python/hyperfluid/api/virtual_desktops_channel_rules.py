# this file is @generated
"""Virtual desktops channel rules API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ChannelLimits,
    ChannelRight,
    ChannelRightLiteral,
    PutVirtualDesktopChannelRulesBody,
    VirtualDesktopChannelRulesResponse,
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
        ChannelLimitsParam,
    )


class AsyncVirtualDesktopsChannelRules(ApiBaseAsync):
    """Virtual desktops channel rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualDesktopsChannelRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualDesktopsChannelRulesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualDesktopChannelRulesResponse:
        """The organization's rule on the session channels of its virtual desktops.

        Returns the stored rule (no rights when the organization never set one:
        nothing is allowed), the ceiling of the installation and the platform for
        this organization, and the effective rights and limits within it. Each
        desktop (its flags) and its host may narrow them further. `updated_by` is
        only there for a caller who may change the rule (`organization:update`)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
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
        return decode_response(response, VirtualDesktopChannelRulesResponse)

    async def update(
        self,
        organization_id: UUID,
        *,
        revision: int,
        rights: t.Sequence[ChannelRight | ChannelRightLiteral],
        limits: ChannelLimits | ChannelLimitsParam | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualDesktopChannelRulesResponse:
        """Replaces the organization's rule on the session channels of its virtual
        desktops.

        Rights are grant names, direction by direction (`clipboard_to_host` is
        the user's paste into the desktop, `clipboard_from_host` the desktop's
        text leaving it…); `drive_from_host` needs `drive_to_host`. A right or a
        limit above the ceiling of the installation or the platform is refused
        with the layer that closes it. The body carries the `revision` the form
        was loaded with (0 when the organization had no rule): when the rule
        changed since, nothing is saved and the answer is `409`
        `CHANNEL_RULE_CHANGED`, so that a form opened earlier never puts back a
        right another administrator turned off. The change is audited
        (`virtual_desktop_channel_rules`, before and after) before it is stored,
        and refused when the audit pipeline cannot take it in `failClosed` mode.
        New sessions get the rule; a right turned off reaches running sessions at
        their next renewal, within about two minutes.

        :param revision: The `revision` of the answer the administrator's form was loaded from. When the stored rule is no longer that one, nothing is written (`409` `CHANNEL_RULE_CHANGED`).
        :param rights: Rights to allow; read as names so an unknown one answers `CHANNEL_RULE_INVALID`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PutVirtualDesktopChannelRulesBody(
                        limits=limits,
                        revision=revision,
                        rights=rights,
                    ),
                    PutVirtualDesktopChannelRulesBody,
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
        return decode_response(response, VirtualDesktopChannelRulesResponse)


class AsyncVirtualDesktopsChannelRulesWithRawResponse:
    """The methods of :class:`AsyncVirtualDesktopsChannelRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualDesktopsChannelRules) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class VirtualDesktopsChannelRules(ApiBaseSync):
    """Virtual desktops channel rules API."""

    @property
    def with_raw_response(self) -> VirtualDesktopsChannelRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualDesktopsChannelRulesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualDesktopChannelRulesResponse:
        """The organization's rule on the session channels of its virtual desktops.

        Returns the stored rule (no rights when the organization never set one:
        nothing is allowed), the ceiling of the installation and the platform for
        this organization, and the effective rights and limits within it. Each
        desktop (its flags) and its host may narrow them further. `updated_by` is
        only there for a caller who may change the rule (`organization:update`)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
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
        return decode_response(response, VirtualDesktopChannelRulesResponse)

    def update(
        self,
        organization_id: UUID,
        *,
        revision: int,
        rights: t.Sequence[ChannelRight | ChannelRightLiteral],
        limits: ChannelLimits | ChannelLimitsParam | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualDesktopChannelRulesResponse:
        """Replaces the organization's rule on the session channels of its virtual
        desktops.

        Rights are grant names, direction by direction (`clipboard_to_host` is
        the user's paste into the desktop, `clipboard_from_host` the desktop's
        text leaving it…); `drive_from_host` needs `drive_to_host`. A right or a
        limit above the ceiling of the installation or the platform is refused
        with the layer that closes it. The body carries the `revision` the form
        was loaded with (0 when the organization had no rule): when the rule
        changed since, nothing is saved and the answer is `409`
        `CHANNEL_RULE_CHANGED`, so that a form opened earlier never puts back a
        right another administrator turned off. The change is audited
        (`virtual_desktop_channel_rules`, before and after) before it is stored,
        and refused when the audit pipeline cannot take it in `failClosed` mode.
        New sessions get the rule; a right turned off reaches running sessions at
        their next renewal, within about two minutes.

        :param revision: The `revision` of the answer the administrator's form was loaded from. When the stored rule is no longer that one, nothing is written (`409` `CHANNEL_RULE_CHANGED`).
        :param rights: Rights to allow; read as names so an unknown one answers `CHANNEL_RULE_INVALID`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PutVirtualDesktopChannelRulesBody(
                        limits=limits,
                        revision=revision,
                        rights=rights,
                    ),
                    PutVirtualDesktopChannelRulesBody,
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
        return decode_response(response, VirtualDesktopChannelRulesResponse)


class VirtualDesktopsChannelRulesWithRawResponse:
    """The methods of :class:`VirtualDesktopsChannelRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualDesktopsChannelRules) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
