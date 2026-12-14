# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edge_type import EdgeType


@dataclasses.dataclass(kw_only=True)
class Edge(BaseModel):
    """A link from a part: it provides an Interface, uses one, or stores data in a Resource."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: str
    """The node path of the part the edge starts from (`shop/web`)."""

    to: str
    """An interface key (`batches/v1`) or a resource id."""

    type: EdgeType

    product: str | None = None
    """`uses` only: the product that provides the Interface, when it is another one."""

    range: str | None = None
    """`uses` only: the versions of the Interface the part accepts (a semver requirement)."""
