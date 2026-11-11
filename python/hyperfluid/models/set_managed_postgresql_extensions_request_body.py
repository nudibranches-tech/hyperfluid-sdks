# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .extension_request_item import ExtensionRequestItem, ExtensionRequestItemParam


@dataclasses.dataclass(kw_only=True)
class SetManagedPostgresqlExtensionsRequestBody(BaseModel):
    """The `SetManagedPostgresqlExtensionsRequestBody` object."""

    extensions: t.Sequence[ExtensionRequestItem | ExtensionRequestItemParam]
    """The complete declared list. An installed extension left out of it stays
    installed and is reported `unmanaged`; dropping is `ensure: absent`."""


class SetManagedPostgresqlExtensionsRequestBodyParam(t.TypedDict):
    """The JSON of :class:`SetManagedPostgresqlExtensionsRequestBody` as a dict, keyed by its JSON names: methods take either."""

    extensions: t.Sequence[ExtensionRequestItem | ExtensionRequestItemParam]
    """The complete declared list. An installed extension left out of it stays
    installed and is reported `unmanaged`; dropping is `ensure: absent`."""
