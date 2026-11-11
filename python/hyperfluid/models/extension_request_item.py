# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .extension_ensure import ExtensionEnsure, ExtensionEnsureLiteral


@dataclasses.dataclass(kw_only=True)
class ExtensionRequestItem(BaseModel):
    """One entry of the declared list."""

    name: str
    """An extension of the platform catalog."""

    ensure: ExtensionEnsure | ExtensionEnsureLiteral | None | Unset = UNSET

    version: str | None | Unset = UNSET
    """Version to install or update to; omitted means the image's."""


class _ExtensionRequestItemParamRequired(t.TypedDict):
    name: str
    """An extension of the platform catalog."""


class ExtensionRequestItemParam(_ExtensionRequestItemParamRequired, total=False):
    """The JSON of :class:`ExtensionRequestItem` as a dict, keyed by its JSON names: methods take either."""

    ensure: ExtensionEnsure | ExtensionEnsureLiteral | None

    version: str | None
    """Version to install or update to; omitted means the image's."""
