# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_isolation_view import (
        NetworkIsolationView,
        NetworkIsolationViewLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class SetHarborNetworkIsolationRequest(BaseModel):
    """The `SetHarborNetworkIsolationRequest` object."""

    network_isolation: NetworkIsolationView | NetworkIsolationViewLiteral


class SetHarborNetworkIsolationRequestParam(t.TypedDict):
    """The JSON of :class:`SetHarborNetworkIsolationRequest` as a dict, keyed by its JSON names: methods take either."""

    network_isolation: NetworkIsolationView | NetworkIsolationViewLiteral
