# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .connection_preset import ConnectionPreset, ConnectionPresetLiteral


@dataclasses.dataclass(kw_only=True)
class OrganizationConnectionSpec(BaseModel):
    """The `OrganizationConnectionSpec` object."""

    client_id: str

    client_secret: str

    display_name: str

    preset: ConnectionPreset | ConnectionPresetLiteral

    issuer_url: str | None | Unset = UNSET

    scopes: str | None | Unset = UNSET


class _OrganizationConnectionSpecParamRequired(t.TypedDict):
    client_id: str

    client_secret: str

    display_name: str

    preset: ConnectionPreset | ConnectionPresetLiteral


class OrganizationConnectionSpecParam(
    _OrganizationConnectionSpecParamRequired, total=False
):
    """The JSON of :class:`OrganizationConnectionSpec` as a dict, keyed by its JSON names: methods take either."""

    issuer_url: str | None

    scopes: str | None
