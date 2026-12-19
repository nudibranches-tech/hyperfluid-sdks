# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .asked_permission import AskedPermission, AskedPermissionParam


@dataclasses.dataclass(kw_only=True)
class FileCodeAccessAskRequest(BaseModel):
    """The `FileCodeAccessAskRequest` object."""

    permissions: t.Sequence[AskedPermission | AskedPermissionParam]
    """The permissions asked for together, 1 to 10."""

    reason: str
    """Why the agent needs them, shown to the owner. 1 to 2000 characters."""


class FileCodeAccessAskRequestParam(t.TypedDict):
    """The JSON of :class:`FileCodeAccessAskRequest` as a dict, keyed by its JSON names: methods take either."""

    permissions: t.Sequence[AskedPermission | AskedPermissionParam]
    """The permissions asked for together, 1 to 10."""

    reason: str
    """Why the agent needs them, shown to the owner. 1 to 2000 characters."""
