# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .upgrade_target import UpgradeTarget


@dataclasses.dataclass(kw_only=True)
class UpgradeEdit(BaseModel):
    """ "Upgrade Yggdrasil UI 1.0 → 1.1": a version the platform offers over the one the product's
    `yggdrasil.yaml` names, proposed with a product-wide look. It writes no Spec item: kept, it
    becomes part of the Task the instruction builds."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: str
    """The version the product names now."""

    name: str
    """The name the platform gives it (`Yggdrasil UI`)."""

    target: UpgradeTarget

    to: str
    """The version offered."""
